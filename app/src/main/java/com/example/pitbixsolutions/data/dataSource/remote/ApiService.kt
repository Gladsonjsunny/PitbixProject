package com.example.pitbixsolutions.data.dataSource.remote

import com.example.pitbixsolutions.data.model.employee.EmployeeDetailsDto
import com.example.pitbixsolutions.data.model.employee.EmployeeList
import com.example.pitbixsolutions.data.model.login.LoginDto
import com.example.pitbixsolutions.data.model.login.RegistrationDto
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @POST("login")
    suspend fun getSignIn(
        @Query("email") email: String,
        @Query("password") password: String,
    ) : LoginDto


   @POST("register")
   suspend fun register(
       @Query("name") name: String,
       @Query("email") email: String,
       @Query("password") password: String,
       @Query("confirm_password") confirmPassword: String,
       @Header("Authorization") authorization: String
   ): RegistrationDto

   @GET("employees")
   suspend fun getEmployeeList(
       @Query("page") page: String,
       @Header("Authorization") authorization: String
   ): EmployeeList

    @GET("employees/{id}")
    suspend fun getEmployeeData(
        @Path("id") id: Int,
        @Header("Authorization") authorization: String
    ): EmployeeDetailsDto




}