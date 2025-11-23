package com.example.pitbixsolutions.data.repository.remote.login_repo


import com.example.pitbixsolutions.data.dataSource.remote.ApiService
import com.example.pitbixsolutions.data.model.login.LoginDto
import com.example.pitbixsolutions.data.model.login.RegistrationDto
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

class LoginRepositoryImpl @Inject constructor(
    private val apiService: ApiService
): LoginRepository {

    override fun logIn(
        email: String,
        password: String
    ): Flow<Resource<LoginDto>> = flow{
       emit(Resource.Loading())
        val data = apiService.getSignIn(email = email, password = password)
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

    override fun register(
        name: String,
        email: String,
        confirmPassword: String,
        password: String,
        token:String
    ): Flow<Resource<RegistrationDto>> =flow{
        emit(Resource.Loading())
        val data = apiService.register(
            name = name, email = email, password = password,
            confirmPassword = confirmPassword, authorization = token
        )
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