package com.example.pitbixsolutions.ui.screens.add_employee

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.Card
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Slider
import androidx.compose.material.SliderDefaults
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.pitbixsolutions.R
import com.example.pitbixsolutions.data.model.employee.EmployeeDataDto
import com.example.pitbixsolutions.data.model.employee.PaymentDetail
import com.example.pitbixsolutions.ui.components.CommonButton
import com.example.pitbixsolutions.ui.components.CommonOutlinedTextField
import com.example.pitbixsolutions.ui.components.CommonText
import com.example.pitbixsolutions.ui.components.ProfileImage
import com.example.pitbixsolutions.ui.screens.employee_details.EmployeeViewModel
import com.example.pitbixsolutions.ui.theme.Background
import com.example.pitbixsolutions.ui.theme.TextColor
import com.example.pitbixsolutions.ui.theme.backgroundAppbarColor
import com.example.pitbixsolutions.ui.theme.borderColor
import com.example.pitbixsolutions.ui.theme.borderColor2
import com.example.pitbixsolutions.ui.theme.placeHolderColor
import com.example.pitbixsolutions.utility.AppFonts
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AddEmployeeScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    /**
     * the final github push
     */
    val employeeAddViewModel: AddEmpViewModel = hiltViewModel()
    var step = remember { mutableStateOf("") }
    var name = remember { mutableStateOf("") }
    var buttonText = remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        name.value="Basic Details"
        step.value="1"
        buttonText.value="Next"
    }


    Box(modifier = Modifier.fillMaxSize()
    ) {
        
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFEFF5FA)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            item {
                Scheme2(step.value, name.value)
            }

            item {
                when (step.value) {
                    "1" -> BasicDetails()
                    "2" -> ConatctDetails()
                    "3" -> SalarySchemeScreen(viewModel = employeeAddViewModel)
                }
            }

            item {
                Spacer(Modifier.height(20.dp))
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CommonButton(
                        text = buttonText.value,
                        enable = true,
                        onClick = {
                            when {
                                step.value == "1" -> {
                                    name.value = "Contact Details"
                                    step.value = "2"
                                    buttonText.value="Next"
                                }
                                step.value == "2" -> {
                                    name.value = "Salary Scheme"
                                    step.value = "3"
                                    buttonText.value="Add Monthly Payment (1/3)"
                                }
                                step.value == "3" -> {

                                }
                            }
                        }
                    )
                }
                Spacer(Modifier.height(30.dp))
            }
        }

    }


}

//
@Composable
fun Scheme2(
    value: String,
    value1: String,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .wrapContentSize()
            .padding(10.dp)
            .background(color = backgroundAppbarColor, shape = RoundedCornerShape(10.dp))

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
                    text = "$value/3",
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
                    text = value1,
                    fontFamily = AppFonts.fontInterRegular,
                    fontSize = 14.sp,
                    color = borderColor
                )
            }
        }
    }
}

@Composable
fun ResumeAdd(
    onClick:()->Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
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
                    painter = painterResource(R.drawable.upload_pdf_icon),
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
                        text = "Upload PDF file or image",
                        fontFamily = AppFonts.fontInterRegular,
                        fontSize = 14.sp,
                        color = placeHolderColor
                    )
                }
            }
        }
    }
}
@Composable
fun BasicDetails(
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier
        .padding(10.dp)
        .fillMaxWidth(),
      horizontalAlignment = Alignment.Start
    ) {
        Box(
            modifier = modifier
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            ProfileImage(
                imageUrl = "",
                imageSize = 125.dp,
                loaderSize = 60.dp,
                holderSize = 125.dp
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        CommonText(
            text = "First Name",
            fontFamily = AppFonts.fontInterSemiBold,
            fontSize=12.sp,
            color=TextColor
        )
        Spacer(modifier = Modifier.height(10.dp))
        CommonOutlinedTextField(
            textState = "",
            onTextChange={},
            title="First Name",
            usernameError=true
        )
        Spacer(modifier = Modifier.height(10.dp))

        CommonText(
            text = "Last Name",
            fontFamily = AppFonts.fontInterSemiBold,
            fontSize=12.sp,
            color=TextColor
        )
        Spacer(modifier = Modifier.height(10.dp))
        CommonOutlinedTextField(
            textState = "",
            onTextChange={},
            title="Last Name",
            usernameError=true
        )
        Spacer(modifier = Modifier.height(10.dp))

        CommonText(
            text = "Date Of birth",
            fontFamily = AppFonts.fontInterSemiBold,
            fontSize=12.sp,
            color=TextColor
        )
        Spacer(modifier = Modifier.height(10.dp))
        CommonOutlinedTextField(
            textState = "",
            onTextChange={},
            title="Date of birth",
            usernameError=true
        )
        Spacer(modifier = Modifier.height(10.dp))

        ResumeAdd(
            onClick = {

            }
        )


    }
}

@Composable
fun ConatctDetails(
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier
        .padding(10.dp)
        .fillMaxWidth(),
        horizontalAlignment = Alignment.Start
    ) {

        CommonText(
            text = "Mobile Number",
            fontFamily = AppFonts.fontInterSemiBold,
            fontSize=12.sp,
            color=TextColor
        )
        Spacer(modifier = Modifier.height(10.dp))
        CommonOutlinedTextField(
            textState = "",
            onTextChange={},
            title="First Name",
            usernameError=true
        )
        Spacer(modifier = Modifier.height(10.dp))

        CommonText(
            text = "Email",
            fontFamily = AppFonts.fontInterSemiBold,
            fontSize=12.sp,
            color=TextColor
        )
        Spacer(modifier = Modifier.height(10.dp))
        CommonOutlinedTextField(
            textState = "",
            onTextChange={},
            title="Last Name",
            usernameError=true
        )
        Spacer(modifier = Modifier.height(10.dp))

        CommonText(
            text = "Address",
            fontFamily = AppFonts.fontInterSemiBold,
            fontSize=12.sp,
            color=TextColor
        )
        Spacer(modifier = Modifier.height(10.dp))
        CommonOutlinedTextField(
            textState = "",
            onTextChange={},
            title="Date of birth",
            usernameError=true
        )

    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun SalarySchemeScreen(
    viewModel: AddEmpViewModel
) {
    val paymentDetails = viewModel.paymentDetails
    var activeMonth by remember { mutableStateOf<Int?>(null) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {

        Row(
            horizontalArrangement = Arrangement.Start,
            modifier = Modifier.fillMaxWidth()
        ) {
            CommonText(
                text = "Contract Period",
                fontSize = 14.sp,
                fontFamily = AppFonts.fontInterSemiBold,
                color = TextColor
            )
        }
        Spacer(Modifier.height(10.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            ContractPeriodRow( viewModel)
            ContractPeriodRow(viewModel)
            ContractPeriodRow( viewModel)
        }

        Spacer(Modifier.height(20.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            CommonText(
                text = "Total Salary",
                fontSize = 14.sp,
                fontFamily = AppFonts.fontInterSemiBold,
                        color = TextColor
            )
            CommonText(
                text = "₹${viewModel.contractAmount.toInt()}",
                        fontSize = 14.sp,
                fontFamily = AppFonts.fontInterSemiBold,
                color = TextColor
            )
        }


        Slider(
            value = viewModel.contractAmount,
            onValueChange = { viewModel.contractAmount = it },
            valueRange = 10000f..500000f,
            colors = SliderDefaults.colors(
                thumbColor =borderColor ,
                disabledThumbColor=borderColor,
                activeTrackColor=borderColor,
                
            )
        )

        Spacer(Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            CommonText(
                text = "₹10,000",
                fontSize = 14.sp,
                fontFamily = AppFonts.fontInterSemiBold,
                color = TextColor
            )
            CommonText(
                text = "₹2,00,000",
                fontSize = 14.sp,
                fontFamily = AppFonts.fontInterSemiBold,
                color = TextColor
            )
        }

        Spacer(Modifier.height(16.dp))


        // PAYMENT ITEMS (Normal Column)
        paymentDetails.forEach { item ->
            PaymentItemCard(
                item = item,
                amount = viewModel.paymentAmount(item.percentage),
                onEdit = { activeMonth = item.month }
            )
        }

        // SAVE BUTTON
        if (viewModel.isAllValid()) {
            Spacer(Modifier.height(20.dp))
            CommonButton(
                text = "Save",
                enable = true,
                onClick = { }
            )
            Spacer(Modifier.height(40.dp))
        }
    }


    // BOTTOM SHEET
    activeMonth?.let { month ->
        PaymentBottomSheet(
            month = month,
            onDismiss = { activeMonth = null },
            onSave = { date, percentage, remarks ->
                viewModel.updatePaymentDetail(month, date, percentage, remarks)
            }
        )
    }
}


@Composable
fun ContractPeriodRow(viewModel: AddEmpViewModel) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(4.dp) // spacing between chips
    ) {
        val contractOptions = listOf(3, 6, 12)

        contractOptions.forEach { months ->
            val selected = viewModel.selectedContractPeriod == months
            OutlinedButton(
                onClick = {
                    if (viewModel.paymentDetails.any { it.date != null || it.percentage != null }) {
                        viewModel.setContractPeriod(months)
                    } else {
                        viewModel.setContractPeriod(months)
                    }
                },
                modifier = Modifier
                    .weight(1f) // equal width for all chips
                    .height(42.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (selected) Color(0xFFEAF5FF) else Color.Transparent
                ),
                border = BorderStroke(1.dp, borderColor)
            ) {
                CommonText(
                    text = "${months} Months",
                    fontSize = 12.sp,
                    color = if (selected) Color(0xFF007AFF) else TextColor
                )
            }
        }
    }
}


@Composable
fun PaymentItemCard(
    item: PaymentDetail,
    amount: Float,
    onEdit: () -> Unit,
    modifier: Modifier = Modifier,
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
            text = "Month ${item.month}",
            fontFamily = AppFonts.fontInterMedium,
            fontSize = 14.sp,
            color = borderColor
        )
    }

    Spacer(modifier = Modifier.height(5.dp))

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .wrapContentSize()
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
                        text = "${item.date ?: "nil"}",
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
                        text = "${item.percentage ?: "nil"}%",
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
                        .weight(1f)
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
                        text = "${item.remarks.ifEmpty { "nil" }}",
                        fontFamily = AppFonts.fontInterRegular,
                        fontSize = 14.sp,
                        color = TextColor
                    )
                }

                Column(
                    modifier =modifier
                        .size(28.dp)
                        .weight(1f),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.End
                ) {

                    Column(
                        modifier =modifier
                            .size(28.dp)
                            .background(color = backgroundAppbarColor, shape = RoundedCornerShape(10.dp))
                        ,
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            modifier = Modifier.width(13.dp).height(15.dp),
                            painter = painterResource(R.drawable.delete_icon),
                            contentDescription = "Email",
                        )
                    }

                }


            }
        }
    }
    Spacer(modifier = modifier.height(20.dp))
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentBottomSheet(
    month: Int,
    onDismiss: () -> Unit,
    onSave: (LocalDate, Float, String) -> Boolean
) {
    var date by remember { mutableStateOf<LocalDate?>(null) }
    var percentage by remember { mutableStateOf("") }
    var remarks by remember { mutableStateOf("") }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState()
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            CommonText(
                text = "Month $month Payment",fontSize = 18.sp, fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(16.dp))

            // Date Picker Field (stub – hook your date picker)
            OutlinedTextField(
                value = date?.toString() ?: "",
                onValueChange = {},
                readOnly = true,
                label = {
                    CommonText(
                        text = "Payment Date",
                    )
                        },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    // Replace with DatePickerDialog
                    date = LocalDate.now().plusDays(1)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                CommonText(
                    text = "Choose Date",
                )

            }

            Spacer(Modifier.height(16.dp))

            // Percentage Field
//            OutlinedTextField(
//                value = percentage,
//                onValueChange = { percentage = it },
//                label = {
//                    CommonText(
//                        text = "Amount %",
//                    )
//                        },
//                modifier = Modifier.fillMaxWidth(),
//                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//                suffix = { Text("%") }
//            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = remarks,
                onValueChange = { remarks = it },
                label = { //Text("Remarks")
                     },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    val success = onSave(
                        date ?: return@Button,
                        percentage.toFloatOrNull() ?: return@Button,
                        remarks
                    )
                    if (success) onDismiss()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                //Text("Save")
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}


