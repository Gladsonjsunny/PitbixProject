package com.example.pitbixsolutions.ui.screens.authscreens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pitbixsolutions.data.repository.remote.login_repo.LoginRepository
import com.example.pitbixsolutions.datastore.UserPreferences
import com.example.pitbixsolutions.utility.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: LoginRepository,
    private val userPreferences: UserPreferences
):ViewModel(){

    private val _loginState = MutableStateFlow(LoginState())
    val loginState: StateFlow<LoginState> get() = _loginState

    private val _registrationState = MutableStateFlow(RegistrationState())
    val registrationState: StateFlow<RegistrationState> get() = _registrationState




    fun saveToken(token:String){
        viewModelScope.launch {
            userPreferences.saveLoginDetails(
                accessToken = token
            )
        }
    }

    fun getLogin(
        email:String,
        password:String
    ){
        viewModelScope.launch {
            repository.logIn(
                email = email,
                password = password
            ).collect { result->
                when(result){
                  is Resource.Error -> {
                      _loginState.value= LoginState(
                          errorMsg =result?.error?.message?:"Something went wrong" ,
                          errorCode=result.error?.code?:-1
                      )
                  }
                    is Resource.Loading -> {
                        _loginState.value= LoginState().copy(isLoading = true)
                    }
                    is Resource.Success -> {
                        _loginState.value= LoginState().copy(response = result.data)
                    }
                }

            }
        }
    }

    fun getRegister(
        name:String,
        email:String,
        password:String,
        confirmPassword:String
    ){
        viewModelScope.launch {
            userPreferences.accessToken.collect { token->
                if(!token.isNullOrBlank()){
                    repository.register(
                        name = name,
                        email = email,
                        password = password,
                        confirmPassword = confirmPassword,
                        token = token
                    ).collect { result->
                        when(result){
                            is Resource.Error -> {
                                _registrationState.value= RegistrationState(
                                    errorMsg =result?.error?.message?:"Something went wrong" ,
                                    errorCode=result.error?.code?:-1
                                )
                            }
                            is Resource.Loading -> {
                                _registrationState.value= RegistrationState().copy(isLoading = true)
                            }
                            is Resource.Success -> {
                                _registrationState.value= RegistrationState().copy(response = result.data)
                            }
                        }

                    }
                }

            }

        }
    }


    fun clearLogin(){
        _loginState.value=LoginState()
    }
}