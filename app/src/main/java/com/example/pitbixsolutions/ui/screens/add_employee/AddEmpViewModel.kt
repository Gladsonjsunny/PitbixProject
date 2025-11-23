package com.example.pitbixsolutions.ui.screens.add_employee

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.pitbixsolutions.data.model.employee.PaymentDetail
import com.example.pitbixsolutions.data.repository.remote.employee_repo.EmployeeRepository
import com.example.pitbixsolutions.datastore.UserPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class AddEmpViewModel @Inject constructor(
    private val repository: EmployeeRepository,
    private val userPreferences: UserPreferences
): ViewModel() {

    var contractAmount by mutableStateOf(200000f)
    var selectedContractPeriod by mutableStateOf(3)

    var paymentDetails = mutableStateListOf<PaymentDetail>()

    val totalPercentage: Float
        get() = paymentDetails.mapNotNull { it.percentage }.sum()

    val remainingPercentage: Float
        get() = 100f - totalPercentage


    fun setContractPeriod(months: Int) {
        selectedContractPeriod = months
        paymentDetails.clear()

        repeat(months) { index ->
            paymentDetails.add(PaymentDetail(month = index + 1))
        }
    }

    fun updatePaymentDetail(
        month: Int,
        date: LocalDate,
        percentage: Float,
        remarks: String
    ): Boolean {

        // Validate future date
        if (date.isBefore(LocalDate.now())) return false

        // Validate chronological order
        val previous = paymentDetails.getOrNull(month - 2)
        if (previous != null && previous.date != null && date.isBefore(previous.date)) {
            return false
        }

        val updatedList = paymentDetails.toMutableList()

        updatedList[month - 1] =
            updatedList[month - 1].copy(date = date, percentage = percentage, remarks = remarks)

        // Validate percentage sum ≤ 100%
        val newTotal =
            updatedList.mapNotNull { it.percentage }.sum()

        if (newTotal > 100f) return false

        // Apply update
        paymentDetails[month - 1] = updatedList[month - 1]
        return true
    }

    fun isAllValid(): Boolean {
        return paymentDetails.all { it.date != null && it.percentage != null } &&
                totalPercentage == 100f
    }

    fun paymentAmount(percentage: Float?): Float {
        return if (percentage == null) 0f else contractAmount * (percentage / 100f)
    }
}