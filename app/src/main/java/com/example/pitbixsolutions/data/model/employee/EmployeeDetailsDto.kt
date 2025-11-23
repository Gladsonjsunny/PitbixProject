package com.example.pitbixsolutions.data.model.employee

data class EmployeeDetailsDto(
    val `data`: EmployeeDataDto
)

data class EmployeeDataDto(
    val address: String,
    val contract_period: Int,
    val created_at: String,
    val date_of_birth: String,
    val designation: String,
    val email: String,
    val first_name: String,
    val gender: String,
    val id: Int,
    val last_name: String,
    val mobile_number: String,
    val monthly_payments: List<MonthlyPaymentData>,
    val profile_image_url: String,
    val resume: String,
    val total_salary: Int,
    val user_id: Int
)

data class MonthlyPaymentData(
    val amount: Int,
    val amount_percentage: Int,
    val created_at: String,
    val id: Int,
    val payment_date: String,
    val remarks: String
)