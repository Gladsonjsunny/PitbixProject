package com.example.pitbixsolutions.data.dataSource.remote.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.pitbixsolutions.data.dataSource.remote.ApiService
import com.example.pitbixsolutions.data.model.employee.EmployeeData
import com.example.pitbixsolutions.utility.Constant


class EmployeeListPagingSource(
    private val serviceApi: ApiService,
    private val token: String
) : PagingSource<Int, EmployeeData>() {

    override fun getRefreshKey(state: PagingState<Int, EmployeeData>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, EmployeeData> {
        return try {
            val position = params.key ?: 1
            val response = serviceApi.getEmployeeList(
                page = position.toString(),
                authorization =token
            )

            val data: List<EmployeeData> = response.data
            if (data.size == Constant.paginationLimit) {
                LoadResult.Page(
                    data = response.data,
                    prevKey = if (position == 1) null else position - 1,
                    nextKey = position + 1
                )
            } else {
                LoadResult.Page(
                    data = response.data,
                    prevKey = if (position == 1) null else position - 1,
                    nextKey = null
                )
            }

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

}