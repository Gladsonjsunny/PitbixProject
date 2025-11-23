package com.example.pitbixsolutions.data.model.employee

import java.time.LocalDate

data class PaymentDetail(
    val month: Int,
    val date: LocalDate? = null,
    val percentage: Float? = null,
    val remarks: String = ""
)