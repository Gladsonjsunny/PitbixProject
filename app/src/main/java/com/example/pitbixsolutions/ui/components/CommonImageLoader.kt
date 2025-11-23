package com.example.pitbixsolutions.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import com.example.pitbixsolutions.R


@Composable
fun ProfileImage(
    imageUrl: String,
    imageSize: Dp =50.dp,
    loaderSize:Dp = 30.dp,
    holderSize:Dp = 50.dp,
) {
    SubcomposeAsyncImage(
        model = imageUrl,
        contentDescription = "image",
        modifier = Modifier
            .size(imageSize)
            .clip(CircleShape),
        contentScale = ContentScale.Crop,
        loading = {
            Box(
                modifier = Modifier
                     .size(loaderSize)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    strokeWidth = 2.dp
                )
            }
        },
        error = {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .size(holderSize)
                   ,
                contentAlignment = Alignment.Center
            ) {
                Image(
                   painter = painterResource(id=R.drawable.profile_placeholder),
                    contentDescription = "place holder",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(holderSize)
                )
            }
        }
    )
}


