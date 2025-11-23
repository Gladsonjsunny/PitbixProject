package com.example.pitbixsolutions.ui.screens.authscreens

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.example.pitbixsolutions.navigation.NavigationScreen
import com.example.pitbixsolutions.ui.components.CommonButton
import com.example.pitbixsolutions.ui.components.CommonOutlinedTextField
import com.example.pitbixsolutions.ui.components.CommonPasswordTextField
import com.example.pitbixsolutions.ui.components.CommonText
import com.example.pitbixsolutions.ui.theme.TextColor
import com.example.pitbixsolutions.utility.AppFonts
import com.example.pitbixsolutions.utility.ValidatorUtils.isPasswordMatch
import com.example.pitbixsolutions.utility.ValidatorUtils.isValidEmail
import com.example.pitbixsolutions.utility.ValidatorUtils.isValidName
import com.example.pitbixsolutions.utility.ValidatorUtils.isValidPassword
import com.example.pitbixsolutions.utility.networkconnection.ConnectionState
import com.example.pitbixsolutions.utility.networkconnection.connectivityState
import kotlinx.coroutines.launch

@Composable
fun RegistrationScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val viewModel : AuthViewModel= hiltViewModel()
    val connection by connectivityState()
    val isConnected = connection == ConnectionState.Available

    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }

    val registerState = viewModel.registrationState.collectAsStateWithLifecycle().value

    val scope = rememberCoroutineScope()

    val isButtonEnable by remember {
        derivedStateOf {
            email.isNotBlank()&& password.isNotBlank()&&confirmPassword.isNotBlank()
        }
    }

    when {


        registerState.response != null -> {
            LaunchedEffect(registerState.response) {
                registerState.response?.let {
                    it.access_token?.let { token -> viewModel.saveToken("Bearer $token") }
                    Toast.makeText(context, "Register Successfully", Toast.LENGTH_SHORT).show()
                    navController.apply {
                        navigate(NavigationScreen.LoginScreen.route) {
                            popUpTo(NavigationScreen.RegistrationScreen.route) { inclusive = false }
                        }
                    }

                }
            }

        }

        registerState.errorCode != null -> {
            LaunchedEffect(registerState.errorCode) {
                registerState.errorCode?.let {
                    if(it == 401){
                        Toast.makeText(context, "UnAuthenticated", Toast.LENGTH_SHORT).show()
                    }else if(it == 403){
                        Toast.makeText(context, registerState.errorMsg, Toast.LENGTH_SHORT).show()
                    }else{
                        Toast.makeText(context, registerState.errorMsg, Toast.LENGTH_SHORT).show()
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
            Row(
                modifier=modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                Column() {
                    CommonText(
                        text = "Enter Name",
                        fontFamily = AppFonts.fontInterSemiBold,
                        fontSize=12.sp,
                        color=TextColor
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    CommonOutlinedTextField(
                        textState = name,
                        onTextChange={name=it},
                        title="Name",
                        usernameError=true
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    CommonText(
                        text = "Email",
                        fontFamily = AppFonts.fontInterSemiBold,
                        fontSize=12.sp,
                        color=TextColor
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    CommonOutlinedTextField(
                        textState = email,
                        onTextChange={email=it},
                        title="Enter Mail Address",
                        usernameError=true
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    CommonText(
                        text = "Password",
                        fontFamily = AppFonts.fontInterSemiBold,
                        fontSize=12.sp,
                        color=TextColor
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    CommonPasswordTextField(
                        password=password,
                        onPasswordChange={password=it},
                        placeholderText="Enter Password (eg:glad@Gjs123)",
                        passwordError=true
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    CommonText(
                        text = "Confirm Password",
                        fontFamily = AppFonts.fontInterSemiBold,
                        fontSize=12.sp,
                        color=TextColor
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    CommonPasswordTextField(
                        password=confirmPassword,
                        onPasswordChange={confirmPassword=it},
                        placeholderText="Enter Password",
                        passwordError=true,
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                    CommonButton(
                        text = "Register",
                        enable=isButtonEnable,
                        onClick={
                            scope.launch {
                                when{
                                    name.isBlank() || !name.isValidName()->{
                                        Toast.makeText(context, "Name only contains characters", Toast.LENGTH_SHORT).show()
                                    }
                                    email.isBlank() || !email.isValidEmail()->{
                                        Toast.makeText(context, "Email is not valid", Toast.LENGTH_SHORT).show()
                                    }
//                                password.isBlank() || !password.trim().isValidPassword()->{
//                                    Toast.makeText(context, "password is not valid", Toast.LENGTH_SHORT).show()
//                                }
                                    !isPasswordMatch(password,confirmPassword)->{
                                        Toast.makeText(context, "password and confirm password should match", Toast.LENGTH_SHORT).show()
                                    }

                                    else ->{
                                        if (isConnected.not()) {
                                            Toast.makeText(context, "Please check your network connection", Toast.LENGTH_SHORT)
                                                .show()
                                            return@launch
                                        }
                                        if (name.isNotBlank() && email.isNotBlank() && confirmPassword.isNotBlank()) {
                                            viewModel.getRegister(name=name,email = email, password = password, confirmPassword = confirmPassword)
                                        }
                                    }
                                }
                            }

                        }
                    )
                }

            }
        }

       if( registerState.isLoading ) {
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