package com.example.pitbixsolutions.ui.screens.authscreens

import com.example.pitbixsolutions.data.model.login.RegistrationDto

data class RegistrationState(
    val response: RegistrationDto?=null,
    val errorMsg:String?=null,
    val errorCode:Int?=null,
    val isLoading:Boolean=false
)
