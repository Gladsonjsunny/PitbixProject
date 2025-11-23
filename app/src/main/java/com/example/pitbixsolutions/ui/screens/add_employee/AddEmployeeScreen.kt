package com.example.pitbixsolutions.ui.screens.add_employee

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.pitbixsolutions.R
import com.example.pitbixsolutions.data.model.employee.EmployeeDataDto
import com.example.pitbixsolutions.ui.components.CommonButton
import com.example.pitbixsolutions.ui.components.CommonOutlinedTextField
import com.example.pitbixsolutions.ui.components.CommonText
import com.example.pitbixsolutions.ui.components.ProfileImage
import com.example.pitbixsolutions.ui.theme.Background
import com.example.pitbixsolutions.ui.theme.TextColor
import com.example.pitbixsolutions.ui.theme.backgroundAppbarColor
import com.example.pitbixsolutions.ui.theme.borderColor
import com.example.pitbixsolutions.ui.theme.borderColor2
import com.example.pitbixsolutions.ui.theme.placeHolderColor
import com.example.pitbixsolutions.utility.AppFonts

@Composable
fun AddEmployeeScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    var step = remember { mutableStateOf("") }
    var name = remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        name.value="Basic Details"
        step.value="1"
    }


    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFFEFF5FA)),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Scheme2(step.value, name.value)
            BasicDetails()
            CommonButton(
                text = "Next",
                enable=true,
                onClick={
                    when{
                        step.value=="1"->{
                            name.value="Contact Details"
                            step.value="2"
                        }
                        step.value==""->{
                            name.value="Salary Scheme"
                            step.value="3"
                        }
                    }

                }
            )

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
        .fillMaxWidth(),
      horizontalAlignment = Alignment.CenterHorizontally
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