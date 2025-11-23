package com.example.pitbixsolutions.ui.screens.employee_details

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.example.pitbixsolutions.R
import com.example.pitbixsolutions.data.model.employee.EmployeeDataDto
import com.example.pitbixsolutions.data.model.employee.MonthlyPaymentData
import com.example.pitbixsolutions.ui.components.CommonText
import com.example.pitbixsolutions.ui.components.ProfileImage
import com.example.pitbixsolutions.ui.theme.Background
import com.example.pitbixsolutions.ui.theme.TextColor
import com.example.pitbixsolutions.ui.theme.borderColor
import com.example.pitbixsolutions.ui.theme.borderColor2
import com.example.pitbixsolutions.ui.theme.placeHolderColor
import com.example.pitbixsolutions.utility.AppFonts
import com.example.pitbixsolutions.utility.networkconnection.ConnectionState
import com.example.pitbixsolutions.utility.networkconnection.connectivityState

@Composable
fun EmployeeDetails(
    navController: NavHostController,
    profileId:String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val connection by connectivityState()
    val isConnected = connection == ConnectionState.Available
    val employeeListViewModel: EmployeeViewModel = hiltViewModel()

    var monthlyPaymentList by remember { mutableStateOf<List<MonthlyPaymentData>>(emptyList()) }
    var employeeData by remember { mutableStateOf<EmployeeDataDto?>(null) }

    val employeeState = employeeListViewModel.empDetailsState.collectAsStateWithLifecycle().value

    LaunchedEffect(profileId) {
        if (isConnected.not()) {
            Toast.makeText(context, "Please check your network connection", Toast.LENGTH_SHORT)
                .show()
            return@LaunchedEffect
        }
        if(!profileId.isBlank()){
            employeeListViewModel.getEmployeeDetails(id=profileId.toIntOrNull()?:0)
        }

    }

    when {


        employeeState.response != null -> {
            LaunchedEffect(employeeState.response) {
                employeeState.response?.let {
                    monthlyPaymentList=it.data.monthly_payments
                    employeeData=it.data
                }
            }

        }

        employeeState.errorCode != null -> {
            LaunchedEffect(employeeState.errorCode) {
                employeeState.errorCode?.let {
                    if(it == 401){
                        Toast.makeText(context, "UnAuthenticated", Toast.LENGTH_SHORT).show()
                    }else if(it == 403){
                        Toast.makeText(context, employeeState.errorMsg, Toast.LENGTH_SHORT).show()
                    }else{
                        Toast.makeText(context, employeeState.errorMsg, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color.White),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally

        )
        {
            LazyColumn(
                modifier=modifier
                    .fillMaxSize()
                    .weight(1f)
                    .padding(10.dp)
                , verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    employeeData?.let {
                        ProfileHeader(
                            data = it
                        )
                        Spacer(modifier = modifier.height(5.dp))
                        PersonalDetails(
                            data = it
                        )
                        Spacer(modifier = modifier.height(5.dp))
                        Resume(
                            data = it
                        )
                        Spacer(modifier = modifier.height(5.dp))

                        Scheme(
                            data = it
                        )

                    }
                }
                itemsIndexed(monthlyPaymentList) { index, item ->
                    PaymentDetails(
                        data = item,
                        count = index+1
                    )
                }


            }
        }

       if(employeeState.isLoading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Color.Blue)
        }
    }
    }


}

@Composable
fun ProfileHeader(
    data:EmployeeDataDto,
    modifier: Modifier = Modifier
) {
  Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      modifier = modifier.fillMaxWidth()
  ) {
      ProfileImage(
          imageUrl = data.profile_image_url.trim(),
          imageSize = 125.dp,
          loaderSize = 60.dp,
          holderSize = 125.dp
      )
      Spacer(modifier = modifier.height(8.dp))
      CommonText(
          text = data.first_name,
          fontFamily = AppFonts.fontInterMedium,
          fontSize = 20.sp,
          color = TextColor
      )
      CommonText(
          text = data.designation,
          fontFamily = AppFonts.fontInterRegular,
          fontSize = 14.sp,
          color = TextColor
      )
  }
}

@Composable
fun PersonalDetails(
    data:EmployeeDataDto,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .wrapContentSize()
            .padding(10.dp)
            .background(color = Color.White, shape = RoundedCornerShape(12.dp))
            .border(
                0.5.dp,
                color = borderColor2, shape = RoundedCornerShape(12.dp)
            )
    ) {
           Column(
               modifier =modifier.fillMaxWidth()
           ) {
               Row(
                   modifier = modifier
                       .padding(start = 10.dp, end = 10.dp, top = 8.dp)
                       .fillMaxWidth(),
                   verticalAlignment = Alignment.CenterVertically,
                   horizontalArrangement = Arrangement.Start
               )
               {
                   Column(
                       modifier =modifier
                           .fillMaxWidth()
                           .weight(1f),
                       verticalArrangement = Arrangement.Center
                   ) {
                       CommonText(
                           text = "Contact Number",
                           fontFamily = AppFonts.fontInterMedium,
                           fontSize = 14.sp,
                           color = TextColor
                       )
                       Spacer(modifier = Modifier.height(5.dp))
                       CommonText(
                           text = data.mobile_number,
                           fontFamily = AppFonts.fontInterRegular,
                           fontSize = 14.sp,
                           color = TextColor
                       )
                   }

                   Column(
                       modifier =modifier
                           .fillMaxWidth()
                           .weight(1f),
                       verticalArrangement = Arrangement.Center
                   ) {
                       CommonText(
                           text = "Email",
                           fontFamily = AppFonts.fontInterMedium,
                           fontSize = 14.sp,
                           color = TextColor
                       )
                       Spacer(modifier = Modifier.height(5.dp))
                       CommonText(
                           text = data.email,
                           fontFamily = AppFonts.fontInterRegular,
                           fontSize = 14.sp,
                           color = TextColor
                       )
                   }

               }
               Spacer(modifier = Modifier.height(8.dp))
               Row(
                   modifier = modifier
                       .padding(start = 10.dp, end = 10.dp, top = 8.dp)
                       .fillMaxWidth(),
                   verticalAlignment = Alignment.CenterVertically,
                   horizontalArrangement = Arrangement.Start
               )
               {
                   Column(
                       modifier =modifier
                           .fillMaxWidth()
                           .weight(1f),
                       verticalArrangement = Arrangement.Center
                   ) {
                       CommonText(
                           text = "Date Of birth",
                           fontFamily = AppFonts.fontInterMedium,
                           fontSize = 14.sp,
                           color = TextColor
                       )
                       Spacer(modifier = Modifier.height(5.dp))
                       CommonText(
                           text = data.date_of_birth,
                           fontFamily = AppFonts.fontInterRegular,
                           fontSize = 14.sp,
                           color = TextColor
                       )
                   }

                   Column(
                       modifier =modifier
                           .fillMaxWidth()
                           .weight(1f),
                       verticalArrangement = Arrangement.Center
                   ) {
                       CommonText(
                           text = "Gender",
                           fontFamily = AppFonts.fontInterMedium,
                           fontSize = 14.sp,
                           color = TextColor
                       )
                       Spacer(modifier = Modifier.height(5.dp))
                       CommonText(
                           text = data.gender,
                           fontFamily = AppFonts.fontInterRegular,
                           fontSize = 14.sp,
                           color = TextColor
                       )
                   }

               }
               Spacer(modifier = Modifier.height(8.dp))

               Row(
                   modifier = modifier
                       .padding(start = 10.dp, end = 10.dp, top = 8.dp, bottom = 8.dp)
                       .fillMaxWidth(),
                   verticalAlignment = Alignment.CenterVertically,
                   horizontalArrangement = Arrangement.Start
               )
               {
                   Column(
                       modifier =modifier
                           .fillMaxWidth()
                           .weight(1f),
                       verticalArrangement = Arrangement.Center
                   ) {
                       CommonText(
                           text = "Address",
                           fontFamily = AppFonts.fontInterMedium,
                           fontSize = 14.sp,
                           color = TextColor
                       )
                       Spacer(modifier = Modifier.height(5.dp))
                       CommonText(
                           text = data.address,
                           fontFamily = AppFonts.fontInterRegular,
                           fontSize = 14.sp,
                           color = TextColor
                       )
                   }

               }
           }
    }
}

@Composable
fun Resume(
    data:EmployeeDataDto,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .wrapContentSize()
            .padding(10.dp)
            .background(color = Color.White, shape = RoundedCornerShape(12.dp))
            .border(
                0.5.dp,
                color = borderColor2, shape = RoundedCornerShape(12.dp)
            )
    ) {
        Row(
            modifier = modifier
                .padding(10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        )
        {
            Row(
                modifier = modifier
                    ,
                verticalAlignment = Alignment.CenterVertically
            ){
                Image(
                    modifier = Modifier
                        .width(44.dp)
                        .height(53.dp),
                    painter = painterResource(R.drawable.pdf_icon),
                    contentDescription = "pdf",
                )
                Spacer(modifier = Modifier.width(5.dp))
                Column(
                    modifier =modifier.
                           fillMaxHeight()
                       ,
                    verticalArrangement = Arrangement.Center
                ) {
                    CommonText(
                        text = "Resume File",
                        fontFamily = AppFonts.fontInterMedium,
                        fontSize = 14.sp,
                        color = TextColor
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    CommonText(
                        text = data.created_at,
                        fontFamily = AppFonts.fontInterRegular,
                        fontSize = 14.sp,
                        color = placeHolderColor
                    )
                }
            }

            Row(
                modifier = modifier
                    .width(50.dp)
                    .height(35.dp).
                    background(color = Background, shape = RoundedCornerShape(5.dp))
                ,
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ){

                CommonText(
                    text = "View",
                    fontFamily = AppFonts.fontInterRegular,
                    fontSize = 14.sp,
                    color = borderColor
                )
            }
        }
    }
}

@Composable
fun Scheme(
    data:EmployeeDataDto,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .wrapContentSize()
            .padding(10.dp)
            .background(color = borderColor2, shape = RoundedCornerShape(10.dp))

    ) {
        Row(
            modifier = modifier
                .padding(20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        )
        {
            Row(
                modifier = modifier
                ,
                verticalAlignment = Alignment.CenterVertically
            ){
                CommonText(
                    text = "Salary Scheme",
                    fontFamily = AppFonts.fontInterSemiBold,
                    fontSize = 14.sp,
                    color = TextColor
                )
            }

            Row(
                modifier = modifier
                ,
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ){

                CommonText(
                    text = "${data.contract_period} Months",
                    fontFamily = AppFonts.fontInterRegular,
                    fontSize = 14.sp,
                    color = borderColor
                )
                Spacer(modifier = modifier.width(5.dp))
                CommonText(
                    text = "₹${data.total_salary}",
                    fontFamily = AppFonts.fontInterRegular,
                    fontSize = 14.sp,
                    color = borderColor
                )
            }
        }
    }
}

@Composable
fun PaymentDetails(
    data: MonthlyPaymentData,
    modifier: Modifier = Modifier,
    count: Int
) {

    Row(
        modifier = modifier
            .padding(start = 10.dp, end = 10.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    )
    {
        CommonText(
            text = "Month ${count}",
            fontFamily = AppFonts.fontInterMedium,
            fontSize = 14.sp,
            color = borderColor
        )
    }


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .wrapContentSize()
            .padding(10.dp)
            .background(color = Color.White, shape = RoundedCornerShape(12.dp))
            .border(
                0.5.dp,
                color = borderColor2, shape = RoundedCornerShape(12.dp)
            )
    )
    {
        Column(
            modifier =modifier.fillMaxWidth()
        ) {
            Row(
                modifier = modifier
                    .padding(10.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            )
            {
                Column(
                    modifier =modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.Center
                ) {
                    CommonText(
                        text = "Payment Date",
                        fontFamily = AppFonts.fontInterMedium,
                        fontSize = 14.sp,
                        color = TextColor
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    CommonText(
                        text = data.payment_date,
                        fontFamily = AppFonts.fontInterRegular,
                        fontSize = 14.sp,
                        color = TextColor
                    )
                }

                Column(
                    modifier =modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.Center
                ) {
                    CommonText(
                        text = "Payment Amount",
                        fontFamily = AppFonts.fontInterMedium,
                        fontSize = 14.sp,
                        color = TextColor
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    CommonText(
                        text = "₹ ${data.amount_percentage}",
                        fontFamily = AppFonts.fontInterRegular,
                        fontSize = 14.sp,
                        color = TextColor
                    )
                }

            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = modifier
                    .padding(10.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            )
            {
                Column(
                    modifier =modifier
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.Center
                ) {
                    CommonText(
                        text = "Remark",
                        fontFamily = AppFonts.fontInterMedium,
                        fontSize = 14.sp,
                        color = TextColor
                    )
                    Spacer(modifier = Modifier.height(5.dp))
                    CommonText(
                        text = data.remarks,
                        fontFamily = AppFonts.fontInterRegular,
                        fontSize = 14.sp,
                        color = TextColor
                    )
                }
            }
        }
    }
    Spacer(modifier = modifier.height(20.dp))
}