package com.example.pitbixsolutions.ui.screens.employee_details

import com.example.pitbixsolutions.data.model.employee.EmployeeDetailsDto

data class EmpDetailsState(
    val response: EmployeeDetailsDto?=null,
    val errorMsg:String?=null,
    val errorCode:Int?=null,
    val isLoading:Boolean=false
)
