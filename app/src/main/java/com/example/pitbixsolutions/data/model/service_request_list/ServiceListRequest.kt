package com.example.pitbixsolutions.data.model.service_request_list

data class ServiceListRequest(
    var tenantId:String,
    var contractId:String,
    var propertyUnitId:String,
    var query:String,
    var statusId:String,
    var priorityId:String,
    var serviceTypeId:String,
    var requestDate:String,
    var pageNumber:String,
    var perPage:String
)