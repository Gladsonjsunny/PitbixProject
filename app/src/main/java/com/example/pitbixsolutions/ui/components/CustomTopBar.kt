package com.example.pitbixsolutions.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pitbixsolutions.R
import com.example.pitbixsolutions.ui.theme.TextColor
import com.example.pitbixsolutions.ui.theme.backgroundAppbarColor
import com.example.pitbixsolutions.ui.theme.backgroundColor
import com.example.pitbixsolutions.ui.theme.lineColor
import com.example.pitbixsolutions.ui.theme.placeHolderColor
import com.example.pitbixsolutions.utility.AppFonts
import com.example.pitbixsolutions.utility.Util

/**
 * this is for topAppBar
 * each page this will change name and add button
 */

@Composable
fun CustomTopAppBar(
    text: String,
    iconResId: Int = R.drawable.back_icon,
    showBackButton:Boolean=true,
    iconSize: Dp = 24.dp,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxWidth()
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .background(color = backgroundAppbarColor)
                .height(86.dp),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween

        ) {

            if(showBackButton){
                // Menu Icon inside rounded box
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        ) {
                            if (Util.Companion.ClickDebounce.isAllowed()) {
                                onBackClick()
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = iconResId),
                        contentDescription = "back",
                        tint = Color.Black,
                        modifier = Modifier
                            .width(iconSize)
                            .height(19.dp)
                    )
                }


            }
            Spacer(modifier = Modifier.width(10.dp))

            // Title Text
            Box(
                modifier = Modifier
                    .padding(bottom = 10.dp)
                    .weight(1f),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = text,
                    fontSize = 20.sp,
                    fontFamily = AppFonts.fontInterSemiBold,
                    color = TextColor
                )
            }
        }
        Divider(
            thickness = 1.dp,
            color = lineColor
        )
    }


}