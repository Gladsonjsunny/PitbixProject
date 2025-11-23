package com.example.pitbixsolutions.data.repository.remote.employee_repo

import androidx.paging.PagingData
import com.example.pitbixsolutions.data.model.employee.EmployeeData
import com.example.pitbixsolutions.data.model.employee.EmployeeDetailsDto
import com.example.pitbixsolutions.utility.Resource
import kotlinx.coroutines.flow.Flow

interface EmployeeRepository {
    fun fetchEmployeeList(token:String): Flow<PagingData<EmployeeData>>
    fun fetchEmployeeDetails(id:Int,token:String): Flow<Resource<EmployeeDetailsDto>>
}