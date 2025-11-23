package com.example.pitbixsolutions.ui.screens.employee_details

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.pitbixsolutions.data.model.employee.EmployeeData
import com.example.pitbixsolutions.navigation.NavigationScreen
import com.example.pitbixsolutions.ui.components.CommonText
import com.example.pitbixsolutions.ui.components.ProfileImage
import com.example.pitbixsolutions.ui.theme.TextColor
import com.example.pitbixsolutions.ui.theme.borderColor
import com.example.pitbixsolutions.utility.AppFonts
import com.example.pitbixsolutions.utility.networkconnection.ConnectionState
import com.example.pitbixsolutions.utility.networkconnection.connectivityState

@Composable
fun EmployeeList(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    val context = LocalContext.current
    val connection by connectivityState()
    val isConnected = connection == ConnectionState.Available
    val employeeListViewModel: EmployeeViewModel = hiltViewModel()

    val employeeList = employeeListViewModel.employeeList.collectAsLazyPagingItems()

    LaunchedEffect(Unit) {
        if (isConnected.not()) {
            Toast.makeText(context, "Please check your network connection", Toast.LENGTH_SHORT)
                .show()
            return@LaunchedEffect
        }
        employeeListViewModel.apiEmployeeList()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFEFF5FA)),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        LazyColumn(
            modifier = modifier
                .fillMaxSize(),
           verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 10.dp)
        ) {
            when{
                employeeList.loadState.refresh is LoadState.Loading->{
                    item {
                        Box(
                            modifier = modifier
                                .fillParentMaxSize()
                                .padding(16.dp)
                            , contentAlignment = Alignment.Center

                        ) {
                            CircularProgressIndicator(color = borderColor)
                        }
                    }
                }
                employeeList.itemCount ==0->{
                    item {
                        Box(
                            modifier = modifier
                                .fillParentMaxSize()
                            , contentAlignment = Alignment.Center

                        ) {
                          CommonText(
                              text = "No Employee list found",
                              fontSize = 16.sp,
                              fontFamily = AppFonts.fontInterMedium,
                              color = TextColor
                          )
                        }
                    }
                }

                else->{
                    items(employeeList.itemCount){index->
                        employeeList[index]?.let { item->
                            ContactItem(
                                item = item,
                                onClick = {id->
                                    navController.apply {
                                        navigate(NavigationScreen.ProfileDetailsScreen.passArgs(id))
                                    }
                                }
                            )
                        }
                    }

                    if(employeeList.loadState.append is LoadState.Loading){
                        item {
                            Box(
                                modifier = modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                                , contentAlignment = Alignment.Center

                            ) {
                                CircularProgressIndicator(color = borderColor)
                            }
                        }
                    }
                }
            }

        }
    }
}

@Composable
fun ContactItem(
    item: EmployeeData,
    onClick:(String)->Unit,
    modifier: Modifier = Modifier
) {

    Row(modifier = modifier
        .fillMaxWidth().
            clickable{
                onClick(item.id.toString())
            }
        .padding(start = 10.dp, end = 10.dp, top = 10.dp)
        ,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProfileImage(
            imageUrl = item.profile_image_url.trim()
        )
        Spacer(modifier = modifier.width(5.dp))
        Column {
            CommonText(
                text = item.first_name,
                fontFamily = AppFonts.fontInterSemiBold,
                fontSize = 16.sp,
                color = TextColor
            )
            Spacer(modifier = modifier.height(5.dp))
            CommonText(
                text = item.mobile_number,
                fontFamily = AppFonts.fontInterRegular,
                fontSize = 14.sp,
                color = TextColor
            )
        }
    }
}

