package com.example.pitbixsolutions.data.repository.remote.employee_repo

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.pitbixsolutions.data.dataSource.remote.ApiService
import com.example.pitbixsolutions.data.dataSource.remote.paging.EmployeeListPagingSource
import com.example.pitbixsolutions.data.model.employee.EmployeeData
import com.example.pitbixsolutions.data.model.employee.EmployeeDetailsDto
import com.example.pitbixsolutions.utility.Constant
import com.example.pitbixsolutions.utility.ErrorResponse
import com.example.pitbixsolutions.utility.ParseErrorBody
import com.example.pitbixsolutions.utility.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import retrofit2.HttpException
import javax.inject.Inject

class EmployeeRepositoryImpl @Inject constructor(
  private val apiService: ApiService
): EmployeeRepository {

    override fun fetchEmployeeList(
        token: String
    ): Flow<PagingData<EmployeeData>> {
        return Pager(
            config = PagingConfig(
                pageSize = Constant.paginationLimit,
                enablePlaceholders = false,
                initialLoadSize = Constant.paginationLimit
            ),
            pagingSourceFactory = {
                EmployeeListPagingSource(apiService, token)
            }, initialKey = 1
        ).flow
    }



    override fun fetchEmployeeDetails(
        id: Int,
        token: String
    ): Flow<Resource<EmployeeDetailsDto>> = flow{
        emit(Resource.Loading())
        val data=apiService.getEmployeeData(id=id,authorization=token)
        emit(Resource.Success(data))
    }.flowOn(Dispatchers.IO)
        .catch { throwable->
            val errorResponse = if(throwable is HttpException){
                ParseErrorBody(throwable)
            }else{
                ErrorResponse(code = -1, message = throwable.message?:"Unknown Error")
            }
            emit(Resource.Error(errorResponse))
        }

}