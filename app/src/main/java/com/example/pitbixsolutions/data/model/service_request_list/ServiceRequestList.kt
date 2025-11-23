package com.example.pitbixsolutions.data.model.service_request_list


data class ServiceRequestList(
    val data: Data,
    val message: String,
    val status: Boolean
)

data class Data(
    val data: List<ServiceList>,
    val no_of_list: Int
)

data class ServiceList(
    val color_code: String,
    val contract_id: Int,
    val contract_no: String,
    val id: Int,
    val priority_name: String,
    val property_unit_name: String,
    val request_date: String,
    val service_request_no: String,
    val service_type_id: Long,
    val status_name: String,
    val work_type_id: Long,
    val service_type_name:String
)