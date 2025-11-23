package com.example.pitbixsolutions.ui.screens.employee_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.pitbixsolutions.data.model.employee.EmployeeData
import com.example.pitbixsolutions.data.model.service_request_list.ServiceList
import com.example.pitbixsolutions.data.repository.remote.employee_repo.EmployeeRepository
import com.example.pitbixsolutions.datastore.UserPreferences
import com.example.pitbixsolutions.ui.screens.authscreens.RegistrationState
import com.example.pitbixsolutions.utility.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EmployeeViewModel @Inject constructor(
    private val repository: EmployeeRepository,
    private val userPreferences: UserPreferences
): ViewModel() {

    private val _serviceList =
        MutableStateFlow<PagingData<ServiceList>>(PagingData.empty())
    val serviceList: StateFlow<PagingData<ServiceList>> get() = _serviceList

    private val _employeeList =
        MutableStateFlow<PagingData<EmployeeData>>(PagingData.empty())
    val employeeList: StateFlow<PagingData<EmployeeData>> get() = _employeeList

    private val _empDetailsState = MutableStateFlow(EmpDetailsState())
    val empDetailsState: StateFlow<EmpDetailsState> get() = _empDetailsState


    fun apiEmployeeList() {
        viewModelScope.launch {
            val token = userPreferences.accessToken.first()
            if (!token.isNullOrBlank()) {
                repository.fetchEmployeeList( token)
                    .cachedIn(viewModelScope)
                    .collect {
                        _employeeList.value = it
                    }
            }
        }
    }

    fun getEmployeeDetails(
        id:Int
    ){
        viewModelScope.launch {
            userPreferences.accessToken.collect { token->
                if(!token.isNullOrBlank()){
                    repository.fetchEmployeeDetails(
                        id = id,
                        token = token
                    ).collect { result->
                        when(result){
                            is Resource.Error -> {
                                _empDetailsState.value= EmpDetailsState(
                                    errorMsg =result?.error?.message?:"Something went wrong" ,
                                    errorCode=result.error?.code?:-1
                                )
                            }
                            is Resource.Loading -> {
                                _empDetailsState.value= EmpDetailsState().copy(isLoading = true)
                            }
                            is Resource.Success -> {
                                _empDetailsState.value= EmpDetailsState().copy(response = result.data)
                            }
                        }

                    }
                }

            }

        }
    }
}