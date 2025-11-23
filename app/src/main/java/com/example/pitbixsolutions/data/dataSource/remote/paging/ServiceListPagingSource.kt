package com.example.pitbixsolutions.data.dataSource.remote.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.pitbixsolutions.data.dataSource.remote.ApiService
import com.example.pitbixsolutions.data.model.service_request_list.ServiceList
import com.example.pitbixsolutions.data.model.service_request_list.ServiceListRequest
import com.example.pitbixsolutions.utility.Constant


class ServiceListPagingSource(
    private val serviceApi: ApiService,
    private val service: ServiceListRequest,
    private val token: String
) : PagingSource<Int, ServiceList>() {

    override fun getRefreshKey(state: PagingState<Int, ServiceList>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ServiceList> {
        return try {
            val position = params.key ?: 1
            val response = serviceApi.getServiceReq(
                tenantId = service.tenantId,
                contractId = service.contractId,
                propertyUnitId = service.propertyUnitId,
                searchId = service.query,
                priorityId = service.priorityId,
                serviceTypeId = service.serviceTypeId,
                status = service.statusId,
                pageNumber = position.toString(),
                perPage = 10.toString(),
                requesterDate = service.requestDate,
                authorization =token
            )

            val data: List<ServiceList> = response.data.data
            if (data.size == Constant.paginationLimit) {
                LoadResult.Page(
                    data = response.data.data,
                    prevKey = if (position == 1) null else position - 1,
                    nextKey = position + 1
                )
            } else {
                LoadResult.Page(
                    data = response.data.data,
                    prevKey = if (position == 1) null else position - 1,
                    nextKey = null
                )
            }

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

}