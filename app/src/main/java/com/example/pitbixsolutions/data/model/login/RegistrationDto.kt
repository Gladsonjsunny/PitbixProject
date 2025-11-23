package com.example.pitbixsolutions.data.model.login

data class RegistrationDto(
    val access_token: String?=null,
    val email:List<String>?=null,
    val password:List<String>?=null,
    val confirm_password:List<String>?=null
)
