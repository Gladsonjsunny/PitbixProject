package com.example.pitbixsolutions.data.dataSource.remote

import com.example.pitbixsolutions.data.model.employee.EmployeeDetailsDto
import com.example.pitbixsolutions.data.model.employee.EmployeeList
import com.example.pitbixsolutions.data.model.login.LoginDto
import com.example.pitbixsolutions.data.model.login.RegistrationDto
import com.example.pitbixsolutions.data.model.service_request_list.ServiceRequestList
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @POST("tenant-app/list-service-request?")
    suspend fun getServiceReq(
        @Query("tenant_id") tenantId: String,
        @Query("contract_id") contractId: String,
        @Query("property_unit_id") propertyUnitId: String,
        @Query("request_date") requesterDate: String,
        @Query("general_search") searchId: String,
        @Query("priority_id") priorityId: String,
        @Query("service_type_id") serviceTypeId: String,
        @Query("status") status: String,
        @Query("page_number") pageNumber: String,
        @Query("per_page") perPage: String,
        @Header("Authorization") authorization: String
    ): ServiceRequestList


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