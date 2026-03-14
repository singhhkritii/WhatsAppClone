package com.android.whatsapp.presentation.viewmodels

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import android.util.Log
import androidx.annotation.experimental.Experimental
import androidx.lifecycle.ViewModel
import com.android.whatsapp.presentation.chat_box.ChatDesignModel
import com.android.whatsapp.presentation.models.Message
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import okio.IOException
import java.io.ByteArrayInputStream
import java.io.InputStream
import kotlin.io.encoding.ExperimentalEncodingApi

class BaseViewModel : ViewModel() {

    private val TAG = "BaseViewModel"

    private val databaseReference = FirebaseDatabase.getInstance().reference

    fun searchUserByPhoneNumber(
        phoneNumber: String,
        callback: (ChatDesignModel?) -> Unit
    ) {

        val currentUser = FirebaseAuth.getInstance().currentUser
        if (currentUser == null) {
            Log.e(TAG, "User is not authenticated")
            callback(null)
            return
        }

        val databaseReference = FirebaseDatabase.getInstance().getReference("users")

        databaseReference
            .orderByChild("phoneNumber")
            .equalTo(phoneNumber)
            .addListenerForSingleValueEvent(object : ValueEventListener {

                override fun onDataChange(dataSnapshot: DataSnapshot) {

                    if (dataSnapshot.exists()) {

                        val user = dataSnapshot.children
                            .firstOrNull()
                            ?.getValue(ChatDesignModel::class.java)

                        callback(user)

                    } else {
                        callback(null)
                    }
                }

                override fun onCancelled(databaseError: DatabaseError) {

                    Log.e(
                        TAG,
                        "Error fetching user: ${databaseError.message}, Details: ${databaseError.details}"
                    )

                    callback(null)
                }
            })
    }

    fun getChatForUser(userId: String, callback: (List<ChatDesignModel>) -> Unit) {

        val chatRef = FirebaseDatabase.getInstance().getReference("users/$userId/chats")

        chatRef.addListenerForSingleValueEvent(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                val chatList = mutableListOf<ChatDesignModel>()

                for (childSnapshot in snapshot.children) {

                    val chat = childSnapshot.getValue(ChatDesignModel::class.java)

                    if (chat != null) {
                        chatList.add(chat)
                    }
                }

                callback(chatList)
            }

            override fun onCancelled(error: DatabaseError) {

                Log.e(TAG, "Error fetching chats: ${error.message}")
                callback(emptyList())
            }
        })
    }

    private val _chatList = MutableStateFlow<List<ChatDesignModel>>(emptyList())
    val chatList = _chatList.asStateFlow()

    init {
        loadChatData()
    }

    fun loadChatData() {

        val currentUserId = FirebaseAuth.getInstance().currentUser?.uid

        if (currentUserId != null) {

            val chatRef = FirebaseDatabase
                .getInstance()
                .getReference("users/$currentUserId/chats")

            chatRef.addValueEventListener(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    val chatList = mutableListOf<ChatDesignModel>()

                    for (childSnapshot in snapshot.children) {

                        val chat = childSnapshot.getValue(ChatDesignModel::class.java)

                        if (chat != null) {
                            chatList.add(chat)
                        }
                    }

                    _chatList.value = chatList
                }

                override fun onCancelled(error: DatabaseError) {

                    Log.e(TAG, "Error fetching chats: ${error.message}")
                }
            })
        }
    }

    fun addChat(newChat: ChatDesignModel) {

        val currentUserId = FirebaseAuth.getInstance().currentUser?.uid

        if (currentUserId != null) {

            val newChatRef = FirebaseDatabase.getInstance()
                .getReference("users/$currentUserId/chats")
                .push()

            newChatRef.setValue(newChat)
                .addOnSuccessListener {
                    Log.d(TAG, "Chat added successfully")
                }
                .addOnFailureListener { exception ->
                    Log.e(TAG, "Error adding chat: ${exception.message}")
                }

        } else {

            Log.e(TAG, "No user is authenticated")
        }
    }

    fun sendMessage(
        senderPhoneNumber: String,
        receiverPhoneNumber: String,
        messageText: String
    ) {

        val messageId = databaseReference.child("messages").push().key ?: return

        val message = Message(
            senderPhoneNumber = senderPhoneNumber,
            message = messageText,
            timestamp = System.currentTimeMillis()
        )

        databaseReference.child("messages")
            .child(senderPhoneNumber)
            .child(receiverPhoneNumber)
            .child(messageId)
            .setValue(message)

        databaseReference.child("messages")
            .child(receiverPhoneNumber)
            .child(senderPhoneNumber)
            .child(messageId)
            .setValue(message)
    }

    fun getMessage(
        senderPhoneNumber: String,
        receiverPhoneNumber: String,
        onNewMessage: (Message) -> Unit
    ) {

        val messageRef = databaseReference.child("messages")
            .child(senderPhoneNumber)
            .child(receiverPhoneNumber)

        messageRef.addChildEventListener(object : ChildEventListener {

            override fun onChildAdded(snapshot: DataSnapshot, previousChildName: String?) {

                val message = snapshot.getValue(Message::class.java)

                if (message != null) {
                    onNewMessage(message)
                }
            }

            override fun onChildChanged(snapshot: DataSnapshot, previousChildName: String?) {}
            override fun onChildRemoved(snapshot: DataSnapshot) {}
            override fun onChildMoved(snapshot: DataSnapshot, previousChildName: String?) {}
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    fun fetchLastMessageForChat(
        senderPhoneNumber: String,
        receiverPhoneNumber: String,
        onLastMessageFetched: (String, String) -> Unit
    ) {

        val chatRef = databaseReference
            .child("messages")
            .child(senderPhoneNumber)
            .child(receiverPhoneNumber)

        chatRef.orderByChild("timestamp").limitToLast(1)
            .addListenerForSingleValueEvent(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    if (snapshot.exists()) {

                        val messageNode = snapshot.children.firstOrNull()

                        val lastMessage =
                            messageNode?.child("message")?.getValue(String::class.java) ?: "No message"

                        val timestamp =
                            messageNode?.child("timestamp")?.getValue(Long::class.java)?.toString()
                                ?: "--:--"

                        onLastMessageFetched(lastMessage, timestamp)

                    } else {
                        onLastMessageFetched("No message", "--:--")
                    }
                }

                override fun onCancelled(error: DatabaseError) {

                    onLastMessageFetched("No message", "--:--")
                }
            })
    }

    fun loadChatList(
        currentUserPhoneNumber: String,
        onChatListLoaded: (List<ChatDesignModel>) -> Unit
    ) {

        val chatList = mutableListOf<ChatDesignModel>()

        val chatRef = databaseReference
            .child("chats")
            .child(currentUserPhoneNumber)

        chatRef.addListenerForSingleValueEvent(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                if (snapshot.exists()) {

                    snapshot.children.forEach { child ->

                        val phoneNumber = child.key ?: return@forEach
                        val name = child.child("name").value as? String ?: "Unknown"
                        val image = child.child("image").value as? String

                        val profileImageBitmap = image?.let { decodeBase64toBitmap(it) }

                        fetchLastMessageForChat(
                            currentUserPhoneNumber,
                            phoneNumber
                        ) { lastMessage, time ->

                            chatList.add(
                                ChatDesignModel(
                                    name = name,
                                    phoneNumber = phoneNumber,
                                    message = lastMessage,
                                    time = time
                                )
                            )

                            if (chatList.size == snapshot.childrenCount.toInt()) {
                                onChatListLoaded(chatList)
                            }
                        }
                    }
                } else {
                    onChatListLoaded(emptyList())
                }
            }


            override fun onCancelled(error: DatabaseError) {
                onChatListLoaded(emptyList())
            }
        })
    }

    private fun decodeBase64toBitmap(base64: String): Bitmap? {
        return try {
            val decodedBytes = Base64.decode(base64, Base64.DEFAULT)

            return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.size)

        } catch (e: IOException) {
             null
        }
    }

    @OptIn(ExperimentalEncodingApi::class)
    fun base64ToBitmap(base64String: String): Bitmap?{
        return try {
            val decodeByte = Base64.decode(base64String, Base64.DEFAULT)
            val inputStream: InputStream = ByteArrayInputStream(decodeByte)
            BitmapFactory.decodeStream(inputStream)
        } catch (e: IOException) {
            null
        }
    }
}