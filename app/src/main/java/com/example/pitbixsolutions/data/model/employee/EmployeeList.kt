package com.example.pitbixsolutions.data.model.employee

data class EmployeeList(
    val `data`: List<EmployeeData>,
    val links: EmployeeLinks,
    val meta: EmployeeMeta
)

data class EmployeeData(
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
    val monthly_payments: List<EmployeeMonthlyPayment>,
    val profile_image_url: String,
    val resume: String,
    val total_salary: Int,
    val user_id: Int
)

data class EmployeeLinks(
    val first: String,
    val last: String,
    val next: Any,
    val prev: Any
)

data class EmployeeMeta(
    val current_page: Int,
    val from: Int,
    val last_page: Int,
    val links: List<EmployeeLink>,
    val path: String,
    val per_page: Int,
    val to: Int,
    val total: Int
)

data class EmployeeLink(
    val active: Boolean,
    val label: String,
    val url: String
)

data class EmployeeMonthlyPayment(
    val amount: Int,
    val amount_percentage: Int,
    val created_at: String,
    val id: Int,
    val payment_date: String,
    val remarks: String
)