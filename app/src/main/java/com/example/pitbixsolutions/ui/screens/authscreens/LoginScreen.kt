package com.example.pitbixsolutions.ui.screens.authscreens

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.OutlinedTextField
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.pitbixsolutions.R
import com.example.pitbixsolutions.navigation.NavigationScreen
import com.example.pitbixsolutions.ui.components.CommonButton
import com.example.pitbixsolutions.ui.components.CommonOutlinedTextField
import com.example.pitbixsolutions.ui.components.CommonPasswordTextField
import com.example.pitbixsolutions.ui.components.CommonText
import com.example.pitbixsolutions.ui.theme.TextColor
import com.example.pitbixsolutions.ui.theme.backgroundColor
import com.example.pitbixsolutions.utility.AppFonts
import com.example.pitbixsolutions.utility.networkconnection.ConnectionState
import com.example.pitbixsolutions.utility.networkconnection.connectivityState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val viewModel: AuthViewModel = hiltViewModel()
    val connection by connectivityState()
    val isConnected = connection == ConnectionState.Available

    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    var errorMessage by rememberSaveable { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    val loginState = viewModel.loginState.collectAsStateWithLifecycle().value

    val isButtonEnable by remember {
        derivedStateOf {
            email.isNotBlank() && password.isNotBlank()
        }
    }

    when {


        loginState.response != null -> {
            LaunchedEffect(loginState.response) {
                loginState.response?.let {

                    it.access_token?.let { token -> viewModel.saveToken("Bearer $token") }
                    Toast.makeText(context, "Sign In Successfully", Toast.LENGTH_SHORT).show()
                    viewModel.clearLogin()
                    navController.apply {
                        navigate(NavigationScreen.EmployeesScreen.route) {
                            popUpTo(NavigationScreen.RegistrationScreen.route) { inclusive = false }
                        }
                    }

                }
            }

        }

        loginState.errorCode != null -> {
            LaunchedEffect(loginState.errorCode) {
                loginState.errorCode?.let {
                    if (it == 401) {
                        Toast.makeText(context, "UnAuthenticated", Toast.LENGTH_SHORT).show()
                    } else if (it == 403) {
                        Toast.makeText(context, loginState.errorMsg, Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, loginState.errorMsg, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFFEFF5FA)),
            horizontalAlignment = Alignment.CenterHorizontally

        )
        {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(25.dp)
            ) {
                Spacer(modifier = Modifier.height(100.dp))
                CommonText(
                    text = "Welcome Back",
                    fontFamily = AppFonts.fontInterSemiBold,
                    fontSize = 32.sp,
                    color = TextColor
                )
                CommonText(
                    text = "Please login to your account",
                    fontFamily = AppFonts.fontInterRegular,
                    fontSize = 16.sp,
                    color = TextColor
                )
                Spacer(modifier = Modifier.height(80.dp))
            }


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .background(
                        color = backgroundColor,
                        shape = RoundedCornerShape(topStart = 15.dp, topEnd = 15.dp)
                    )
                    .padding(25.dp)

            ) {
                Column() {

                    CommonOutlinedTextField(
                        textState = email,
                        onTextChange = { email = it },
                        title = "Email",
                        usernameError = false,
                        startIcon = R.drawable.mail_icon
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    CommonPasswordTextField(
                        password = password,
                        onPasswordChange = { password = it },
                        placeholderText = "Password",
                        passwordError = false,
                        startIcon = R.drawable.key_icon
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    CommonButton(
                        text = "Sign In",
                        enable = isButtonEnable,
                        onClick = {
                            scope.launch {
                                if (isConnected.not()) {
                                    Toast.makeText(
                                        context,
                                        "Please check your network connection",
                                        Toast.LENGTH_SHORT
                                    )
                                        .show()
                                    return@launch
                                }
                                if (email.isNotBlank() && password.isNotBlank()) {
                                    viewModel.getLogin(email = email, password = password)
                                }
                            }

                        }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                navController.apply {
                                    navigate(NavigationScreen.RegistrationScreen.route) {
                                        popUpTo(NavigationScreen.RegistrationScreen.route) {
                                            inclusive = true
                                        }
                                    }
                                }
                            },
                        horizontalArrangement = Arrangement.Center
                    ) {
                        CommonText(
                            text = "Register Now",
                            fontFamily = AppFonts.fontInterMedium,
                            fontSize = 12.sp,
                            color = TextColor
                        )
                    }


                }
            }
        }

        if (loginState.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator(color = Color.Blue)
            }
        }
    }

}