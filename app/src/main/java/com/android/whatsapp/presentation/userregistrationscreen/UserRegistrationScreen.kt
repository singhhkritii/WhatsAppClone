package com.android.whatsapp.presentation.userregistrationscreen

import android.app.Activity
import android.content.ContentValues.TAG
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.activity.compose.LocalActivity
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.android.whatsapp.R
import com.android.whatsapp.presentation.navigation.Routes
import com.android.whatsapp.presentation.viewmodels.AuthState
import com.android.whatsapp.presentation.viewmodels.PhoneAuthViewModel
import com.android.whatsapp.utils.SessionManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserRegistrationScreen(
    navController: NavController,
    phoneAuthViewModel: PhoneAuthViewModel
) {
    val context = LocalContext.current
    val activity = LocalActivity.current as Activity
    val authState by phoneAuthViewModel.authState.collectAsState()

    var expanded by remember { mutableStateOf(false) }
    var selectedCountry by remember { mutableStateOf("India") }
    var countryCode by remember { mutableStateOf("+91") }
    var phoneNumber by remember { mutableStateOf("") }
    var otp by remember { mutableStateOf("") }
    var verificationId by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .statusBarsPadding()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Enter your Phone Number",
            fontSize = 20.sp,
            color = colorResource(R.color.dark_green),
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "WhatsApp will need to verify your phone number.",
            textAlign = TextAlign.Center
        )

        Text(
            text = "What's my number?",
            color = colorResource(R.color.light_green)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Country selector
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {

                TextField(
                    value = selectedCountry,
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier
                        .menuAnchor()
                        .width(220.dp),
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = null,
                            tint = colorResource(R.color.light_green)
                        )
                    }
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {

                    listOf("India", "USA", "China", "Canada").forEach { country ->

                        DropdownMenuItem(
                            text = { Text(country) },
                            onClick = {

                                selectedCountry = country

                                countryCode = when (country) {
                                    "India" -> "+91"
                                    "USA" -> "+1"
                                    "China" -> "+86"
                                    "Canada" -> "+1"
                                    else -> "+91"
                                }

                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (verificationId == null) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {

                TextField(
                    value = countryCode,
                    onValueChange = { countryCode = it },
                    modifier = Modifier.width(80.dp),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone
                    )
                )

                Spacer(modifier = Modifier.width(8.dp))

                TextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Phone Number") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone
                    )
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {

                    if (phoneNumber.isNotEmpty()) {

                        val fullPhoneNumber = "$countryCode$phoneNumber"

                        phoneAuthViewModel.sendVerificationCode(
                            fullPhoneNumber,
                            activity
                        )
                    } else {
                        Toast.makeText(
                            activity,
                            "Please enter a valid phone number",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.dark_green)
                )
            ) {

                Text(
                    text = "Send OTP",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.surface
                )
            }

        } else {

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Enter OTP",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(R.color.dark_green)
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = otp,
                onValueChange = { otp = it },
                placeholder = { Text("Enter OTP") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (otp.isNotEmpty() && verificationId != null) {
                        phoneAuthViewModel.verifyCode(otp, activity)
                    } else {
                        Toast.makeText(
                            activity,
                            "Please enter a valid OTP",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }, shape = RoundedCornerShape(6.dp), colors = ButtonDefaults.buttonColors(
                    colorResource(R.color.dark_green)
                )
            ) {
                Text("Verify OTP")
            }
        }

        if (authState is AuthState.CodeSent) {
            verificationId = (authState as AuthState.CodeSent).verificationId
        }

        if (authState is AuthState.Loading) {
            Spacer(modifier = Modifier.height(16.dp))
            CircularProgressIndicator()
        }

        if (authState is AuthState.Success) {
            Log.d(TAG, "LoginSuccessful")

            SessionManager.setLogin(context)
            phoneAuthViewModel.resetAuthState()

            navController.navigate(Routes.UserProfileScreen) {
                popUpTo(Routes.UserRegistrationScreen) { inclusive = true }
            }
        }

        if (authState is AuthState.Error) {
            val errorMessage = (authState as AuthState.Error).message
            Toast.makeText(activity, errorMessage, Toast.LENGTH_SHORT).show()
            phoneAuthViewModel.resetAuthState()

        }
    }
}