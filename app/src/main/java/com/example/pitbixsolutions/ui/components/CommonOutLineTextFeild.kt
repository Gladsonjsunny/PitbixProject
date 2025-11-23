package com.example.pitbixsolutions.ui.components

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pitbixsolutions.R
import com.example.pitbixsolutions.ui.theme.TextColor
import com.example.pitbixsolutions.ui.theme.backgroundColor
import com.example.pitbixsolutions.ui.theme.borderColor
import com.example.pitbixsolutions.ui.theme.placeHolderColor
import com.example.pitbixsolutions.utility.AppFonts

@Composable
fun CommonOutlinedTextField(
    textState: String,
    onTextChange: (String) -> Unit,
    title: String,
    usernameError: Boolean=false,
    startIcon:Int?=null,
) {

    OutlinedTextField(
        value = textState,
        onValueChange = {
            onTextChange(it)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .padding(top = 5.dp, bottom = 5.dp)
            .background(
                Color.White,
                shape = RoundedCornerShape(10.dp)
            )
            .border(
                1.dp,
                if (usernameError)
                    borderColor
                else
                    Color.White,
                shape = RoundedCornerShape(10.dp)
            ),
        leadingIcon= if(!usernameError){{

                startIcon?.let {
                    Icon(
                        modifier = Modifier.size(20.dp),
                        painter = painterResource(id = it),
                        contentDescription = "Email",
                        tint = TextColor
                    )
                }}
        }else null,
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            cursorColor = Color.Black

        ), keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next
        ),
        // isError = usernameError.isNotEmpty(),
        placeholder = {
            if (textState.isEmpty()) Text(
                title,
                color = placeHolderColor,
                fontSize = 12.sp,
            )

        }, textStyle = TextStyle(
            color = Color.Black,
            fontSize = 14.sp,

        )
    )
}


@Composable
fun CommonPasswordTextField(
    password: String,
    onPasswordChange: (String) -> Unit,
    placeholderText: String,
    passwordError: Boolean=false,
    startIcon:Int?=null,
) {

    var isPasswordVisible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = password,
        onValueChange = onPasswordChange,
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .padding(top = 5.dp, bottom = 5.dp)
            .background(
                Color.White,
                shape = RoundedCornerShape(10.dp)
            )
            .border(
                1.dp,
                if (passwordError)
                    borderColor
                else
                    Color.White,
                shape = RoundedCornerShape(10.dp)
            ),
        visualTransformation = if (isPasswordVisible)
            VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Done
        ),
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            cursorColor = Color.Black

        ),
        // isError = passwordError.isNotEmpty(),
        leadingIcon= if(!passwordError){
            {
                startIcon?.let {
                    Icon(
                        modifier = Modifier.size(20.dp),
                        painter = painterResource(startIcon),
                        contentDescription = "Email",
                        tint = TextColor
                    )
                }
            }
        }else null,
        trailingIcon = {
            IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                Icon(
                    modifier = Modifier.size(20.dp),
                    painter = painterResource(
                        id = if (isPasswordVisible) R.drawable.eye_open_icon else R.drawable.eye_close_icon
                    ),
                    contentDescription = if (isPasswordVisible) "Hide password" else "Show password",
                    tint = TextColor
                )
            }
        },
        placeholder = {
            if (password.isEmpty()) Text(
                placeholderText,
                color = placeHolderColor,
                fontSize = 12.sp,
            )

        },

        textStyle = TextStyle(
            color = Color.Black,
            fontSize = 14.sp
        )
    )
}

@Composable
fun CommonButton(
    text:String,
    enable:Boolean = true,
    onClick:()->Unit
){
    Button(
        onClick=onClick,
        enabled = enable,
        modifier = Modifier
            .fillMaxWidth().height(50.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF2F80ED),
            contentColor=Color.White,
            disabledContainerColor=Color(0xFF2F80ED),
            disabledContentColor=Color.White
        )
    ) {
        CommonText(
            text = text,
            fontFamily = AppFonts.fontInterMedium,
            fontSize=12.sp,
            color = Color.White
        )
    }
}




@SuppressLint("ModifierParameter")
@Composable
fun CommonText(
    text: String,
    fontSize: TextUnit = 16.sp,
    fontFamily: FontFamily=FontFamily.Default,
    color: Color = Color.Black,
    fontWeight: FontWeight? = null,
    modifier: Modifier = Modifier,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
    fontStyle: FontStyle? = FontStyle.Normal
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        maxLines = maxLines,
        overflow = overflow,
        textAlign = textAlign,
        fontStyle = fontStyle,
        style = TextStyle(
            fontSize = fontSize,
            fontFamily = fontFamily,
            fontWeight = fontWeight ?: FontWeight.Normal
        )
    )
}