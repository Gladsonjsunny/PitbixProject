package com.example.pitbixsolutions.ui.screens.mainscreen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.pitbixsolutions.R
import com.example.pitbixsolutions.navigation.NavigationGraph
import com.example.pitbixsolutions.navigation.NavigationScreen
import com.example.pitbixsolutions.navigation.currentRoute
import com.example.pitbixsolutions.navigation.navigationTitle
import com.example.pitbixsolutions.ui.components.CustomTopAppBar

@SuppressLint("ContextCastToActivity")
@Composable
fun MainScreen()
{
    val navController = rememberNavController()
    val currentRoute = currentRoute(navController)

    val hideTopBarAndBottomRoutes = listOf(
       NavigationScreen.LoginScreen.route
    )
    val hideBackButton = listOf(
        NavigationScreen.EmployeesScreen.route,
        NavigationScreen.ProfileDetailsScreen.route
    )
    val shouldShowBack = currentRoute !in hideBackButton
    val shouldShowBars = currentRoute !in hideTopBarAndBottomRoutes

    Scaffold (
        topBar = {
            if (shouldShowBars) {
                CustomTopAppBar(
                    text = navigationTitle(navController),
                    showBackButton = shouldShowBack,
                    iconResId = R.drawable.back_icon,
                    onBackClick={
                        navController.popBackStack()
                    }
                )
            }
        },
        floatingActionButton ={
            if(!shouldShowBack){
                FloatingActionButton(
                    onClick = {
                        navController.apply {
                            navigate(NavigationScreen.AddEmployeesScreen.route)
                        }
                    },
                    shape = CircleShape,
                    modifier = Modifier
                        .padding(bottom = 40.dp),
                    containerColor = Color(0xFF2F80ED)
                ) {
                    Icon(imageVector = Icons.Default.Add,
                        contentDescription = "Add",
                        tint = Color.White
                    )
                }
            }

        },
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ){ padding ->
        Box(Modifier.padding(padding)
        ) {
            NavigationGraph(navController)
        }
    }
}

