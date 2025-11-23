package com.example.pitbixsolutions.utility

object ValidatorUtils {

    private val nameRegex = Regex("^[A-Za-z ]+$")

    private val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")

    fun String.isValidName(): Boolean {
        if (this.isBlank()) return false
        return this.trim().matches(nameRegex)
    }


    fun String.isValidEmail(): Boolean {
        if (this.isBlank()) return false
        return this.trim().matches(emailRegex)
    }

    fun String.isValidPassword(): Boolean {
        val regex = Regex("^(?=.[0-9])(?=.[a-z])(?=.[A-Z])(?=.[@!?_]).{5,}$")
        return this.matches(regex)
    }

    fun isPasswordMatch(password:String,confirm:String): Boolean{
        return password==confirm
    }
}