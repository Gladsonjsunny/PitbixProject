package com.example.pitbixsolutions.utility

import com.google.gson.JsonObject
import org.json.JSONObject
import retrofit2.HttpException

fun ParseErrorBody(exception: HttpException): ErrorResponse{
    return try {
        val errorJson = exception.response()?.errorBody()?.string()
        val jsonObject = JSONObject(errorJson?:"{}")
        val code = jsonObject.optInt("code",exception.code())
        val message = jsonObject.optString("message","Unknown Error")
        ErrorResponse(code,message)
    }catch (e: Exception){
        ErrorResponse(code = -1, message = e.message?:"Failed to parse error")
    }
}