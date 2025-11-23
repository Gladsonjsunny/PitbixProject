package com.example.pitbixsolutions.ui.screens.service_request

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.pitbixsolutions.R
import com.example.pitbixsolutions.data.model.service_request_list.ServiceList
import com.example.pitbixsolutions.data.model.service_request_list.ServiceListRequest
import com.example.pitbixsolutions.ui.components.CommonText
import com.example.pitbixsolutions.ui.screens.employee_details.EmployeeViewModel
import com.example.pitbixsolutions.utility.AppFonts
import com.example.pitbixsolutions.utility.DateUtility.Companion.parseDateFormat
import com.example.pitbixsolutions.utility.networkconnection.ConnectionState
import com.example.pitbixsolutions.utility.networkconnection.connectivityState

@Composable
fun ServiceRequest(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val connection by connectivityState()
    val isConnected = connection == ConnectionState.Available
    val serviceListViewModel: EmployeeViewModel = hiltViewModel()
    val serviceList = serviceListViewModel.serviceList.collectAsLazyPagingItems()
    LaunchedEffect(Unit) {
        if (isConnected.not()) {
            Toast.makeText(context, "Please check your network connection", Toast.LENGTH_SHORT)
                .show()
            return@LaunchedEffect
        }
        //tenant_id=71&contract_id=148&property_unit_id=403
            val service = ServiceListRequest(
                tenantId = "71",
                contractId = "148",
                propertyUnitId = "403",
                query = "",
                statusId = "",
                pageNumber = "1",
                perPage = "10",
                priorityId = "",
                serviceTypeId = "",
                requestDate = ""
            )

    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(15.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LazyColumn(
            modifier =
                Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 10.dp)
        ) {

            when {
                // Initial loading (first page)
                serviceList.loadState.refresh is LoadState.Loading -> {
                    item {
                        Box(
                            modifier = Modifier.fillParentMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(color = Color.Blue)
                            }
                        }


                    }
                }

                serviceList.itemCount == 0 -> {
                    item {
                        Box(
                            modifier = Modifier.fillParentMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {

                            CommonText(
                                text = "No Service Requests Available",
                                fontSize = 16.sp,
                                fontFamily = AppFonts.fontInterMedium,
                                color = Color.Black
                            )
                        }
                    }
                }

                else -> {
                    items(serviceList.itemCount) { index ->
                        serviceList[index]?.let { service ->
                            serviceRequestItem(
                                item = service,
                                context = context,
                                navController = navController,
                            )
                        }
                    }

                    if (serviceList.loadState.append is LoadState.Loading) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(color = Color.Blue)
                            }
                        }
                    }
                }
            }

        }
    }


}

@Composable
fun serviceRequestItem(
    item: ServiceList,
    context: Context,
    navController: NavHostController,
) {

    val tabStyle = item.status_name.getTabColorAndIcon()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 0.5.dp, shape = RoundedCornerShape(10.dp))
            .background(
                color = Color.White,
                shape = RoundedCornerShape(10.dp)
            )
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) {

            }
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .background(
                    color = tabStyle.color,
                    shape = RoundedCornerShape(10.dp)
                )
                .size(40.dp)
                .padding(10.dp)
                .wrapContentSize(),
        ) {
            Image(
                painter = painterResource(tabStyle.iconRes),
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(20.dp)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 10.dp)
                .weight(1f),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {


            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.service_request_no,
                    style = TextStyle(
                        color = Color.Black,
                        fontFamily = AppFonts.fontInterMedium,
                        fontSize = 14.sp
                    )
                )

                Text(
                    text = item.priority_name,
                    textAlign = TextAlign.End,
                    style = TextStyle(
                        color = Color.Black,
                        fontFamily = AppFonts.fontInterMedium,
                        fontSize = 12.sp
                    )
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                parseDateFormat(item.request_date)?.let {
                    Text(
                        text = it,
                        style = TextStyle(
                            color = Color.Black,
                            fontFamily = AppFonts.fontInterRegular
                        ),
                        fontSize = 12.sp
                    )
                }

                Text(
                    text = item.service_type_name,
                    textAlign = TextAlign.End,
                    style = TextStyle(
                        color = Color.Black,
                        fontFamily = AppFonts.fontInterSemiBold,
                        fontSize = 14.sp
                    )
                )


            }


        }

    }
}

data class TabStyle(val color: Color, val iconRes: Int)

fun String.getTabColorAndIcon(): TabStyle {
    return when (this) {
        "Open" -> TabStyle(Color(0xFFFFCC00), R.drawable.open)
        "Re Opened" -> TabStyle(Color(0xFF7B00FF), R.drawable.tab_reopen_icon)
        "In Progress" -> TabStyle( Color(0xFFFFA500), R.drawable.inprogress)
        "Closed" -> TabStyle(Color(0xFF0000FF), R.drawable.closed)
        "All" -> TabStyle(Color(0xFF000000), 0)
        else -> TabStyle(Color(0xFF008000), R.drawable.resolved)
    }
}