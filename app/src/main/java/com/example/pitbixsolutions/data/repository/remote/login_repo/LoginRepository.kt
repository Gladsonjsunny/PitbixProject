package com.example.pitbixsolutions.data.repository.remote.login_repo

import com.example.pitbixsolutions.data.model.login.LoginDto
import com.example.pitbixsolutions.data.model.login.RegistrationDto
import com.example.pitbixsolutions.utility.Resource
import kotlinx.coroutines.flow.Flow

interface LoginRepository {
    fun logIn(email:String,password:String): Flow<Resource<LoginDto>>
    fun register(name:String,email:String,confirmPassword:String,password:String,token:String): Flow<Resource<RegistrationDto>>
}