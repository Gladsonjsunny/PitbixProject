package com.example.pitbixsolutions.utility

sealed class Resource<T>(
    val data: T? = null,
    val error: ErrorResponse? = null
) {
    class Success<T>(data: T) : Resource<T>(data)
    class Error<T>(error: ErrorResponse) : Resource<T>(error = error)
    class Loading<T> : Resource<T>()
}

data class ErrorResponse(
    val code: Int,
    val message: String
)