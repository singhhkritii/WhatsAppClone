package com.android.whatsapp.presentation.homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.android.whatsapp.R
import com.android.whatsapp.presentation.bottomnavigation.BottomNavigation
import com.android.whatsapp.presentation.chat_box.ChatDesign
import com.android.whatsapp.presentation.chat_box.ChatDesignModel
import com.android.whatsapp.presentation.navigation.Routes
import com.android.whatsapp.presentation.viewmodels.BaseViewModel
import com.google.firebase.auth.FirebaseAuth

private const val TAG = "HomeScreen"

@Composable
fun HomeScreen(
    navHostController: NavHostController,
    homeBaseViewModel: BaseViewModel
) {

    val chatData by homeBaseViewModel.chatList.collectAsState()
    val userId = FirebaseAuth.getInstance().currentUser?.uid

    var showMenu by remember { mutableStateOf(false) }
    var isSearching by remember { mutableStateOf(false) }
    var searchText by remember { mutableStateOf("") }
    var showPopup by remember { mutableStateOf(false) }

    LaunchedEffect(userId) {
        userId?.let { homeBaseViewModel.loadChatData() }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showPopup = true },
                containerColor = colorResource(R.color.light_green),
                contentColor = MaterialTheme.colorScheme.surface,
                modifier = Modifier.size(65.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.add_chat_icon),
                    contentDescription = null,
                    modifier = Modifier.size(28.dp),
                    tint = MaterialTheme.colorScheme.surface
                )
            }
        },

        bottomBar = {
            BottomNavigation(
                navHostController = navHostController,
                selectedItem = 0
            )
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.surface)
                .fillMaxSize()
        ) {

            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier.fillMaxWidth()) {

                if (isSearching) {

                    TextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        placeholder = { Text("Search", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                        singleLine = true,
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(start = 12.dp)
                            .fillMaxWidth(0.8f)
                    )

                } else {

                    Text(
                        text = "WhatsApp",
                        fontSize = 28.sp,
                        color = colorResource(R.color.light_green),
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(start = 12.dp),
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(modifier = Modifier.align(Alignment.CenterEnd)) {

                    IconButton(
                        onClick = {
                            isSearching = !isSearching
                            searchText = ""
                        }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.search),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    IconButton(onClick = { showMenu = !showMenu }) {

                        Icon(
                            painter = painterResource(R.drawable.more),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )

                        DropdownMenu(
                            expanded = showMenu,
                            onDismissRequest = { showMenu = false },
                            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
                        ) {

                            DropdownMenuItem(
                                text = { Text("New Group") },
                                onClick = { showMenu = false }
                            )

                            DropdownMenuItem(
                                text = { Text("New Broadcast") },
                                onClick = { showMenu = false }
                            )

                            DropdownMenuItem(
                                text = { Text("Linked Devices") },
                                onClick = { showMenu = false }
                            )

                            DropdownMenuItem(
                                text = { Text("Starred Messages") },
                                onClick = { showMenu = false }
                            )

                            DropdownMenuItem(
                                text = { Text("Settings") },
                                onClick = {
                                    showMenu = false
                                    navHostController.navigate(Routes.SettingsScreen)
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(12.dp))

            if (showPopup) {
                AddUserPopup(
                    onDismiss = { showPopup = false },
                    onUserAdded = { newUser ->
                        homeBaseViewModel.addChat(newUser)
                        showPopup = false
                    },
                    baseViewModel = homeBaseViewModel
                )
            }

            LazyColumn {

                items(chatData) { chat ->

                    ChatDesign(
                        chatDesignModel = chat,
                        baseViewModel = homeBaseViewModel,
                        onClick = {
                            navHostController.navigate(
                                Routes.ChatScreen.createRoutes(
                                    phoneNumber = chat.phoneNumber ?: ""
                                )
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun AddUserPopup(
    onDismiss: () -> Unit,
    onUserAdded: (ChatDesignModel) -> Unit,
    baseViewModel: BaseViewModel
) {

    var phoneNumber by remember { mutableStateOf("") }
    var isSearching by remember { mutableStateOf(false) }
    var userFound by remember { mutableStateOf<ChatDesignModel?>(null) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {

        TextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { Text("Enter Phone Number") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row {

            Button(
                onClick = {

                    isSearching = true

                    baseViewModel.searchUserByPhoneNumber(phoneNumber) { user ->
                        isSearching = false
                        userFound = user
                    }
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.light_green)
                )
            ) {
                Text("Search")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = { onDismiss() },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.light_green)
                )
            ) {
                Text("Cancel")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (isSearching) {
            Text("Searching...", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        userFound?.let {

            Column {

                Text("User Found ${it.name}")

                Button(
                    onClick = {
                        onUserAdded(it)
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorResource(R.color.light_green)
                    )
                ) {
                    Text("Add to Chat")
                }
            }

        } ?: run {

            if (!isSearching) {
                Text(
                    text = "No User found with this Phone Number",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}