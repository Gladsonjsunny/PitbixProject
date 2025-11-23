package com.example.pitbixsolutions.ui.screens.authscreens

import com.example.pitbixsolutions.data.model.login.LoginDto

data class LoginState(
    val response: LoginDto?=null,
    val errorMsg:String?=null,
    val errorCode:Int?=null,
    val isLoading:Boolean=false
)
