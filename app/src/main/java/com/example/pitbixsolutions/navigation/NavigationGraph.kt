package com.example.pitbixsolutions.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.example.pitbixsolutions.R
import com.example.pitbixsolutions.ui.screens.add_employee.AddEmployeeScreen
import com.example.pitbixsolutions.ui.screens.authscreens.LoginScreen
import com.example.pitbixsolutions.ui.screens.authscreens.RegistrationScreen
import com.example.pitbixsolutions.ui.screens.employee_details.EmployeeDetails
import com.example.pitbixsolutions.ui.screens.employee_details.EmployeeList

@Composable
fun NavigationGraph(
    navController: NavHostController,
) {
    NavHost(
        navController =navController,
        startDestination= NavigationScreen.LoginScreen.route
    ) {

        composable (
            route = NavigationScreen.LoginScreen.route
        ){
            LoginScreen(
                navController = navController
            )
        }

        composable (
            route = NavigationScreen.RegistrationScreen.route
        ){
            RegistrationScreen(
                navController = navController
            )
        }

        composable (
            route = NavigationScreen.EmployeesScreen.route
        ){
            EmployeeList(
                navController = navController
            )
        }
        composable (
            route = NavigationScreen.AddEmployeesScreen.route
        ){
            AddEmployeeScreen(
                navController = navController
            )
        }
        composable (
            route = NavigationScreen.ProfileDetailsScreen.route,
            arguments = listOf(
                navArgument("profileId"){type = NavType.StringType}
            )
        ){backStackEntry ->
            val profileId = backStackEntry.arguments?.getString("profileId") ?: ""
            EmployeeDetails(
                navController = navController,
                profileId = profileId
            )
        }

    }
}

@Composable
fun navigationTitle(navController: NavController): String {
    return when (currentRoute(navController)) {
        NavigationScreen.RegistrationScreen.route -> stringResource(id = R.string.register)
        NavigationScreen.EmployeesScreen.route -> stringResource(id = R.string.employees)
        NavigationScreen.AddEmployeesScreen.route -> stringResource(id = R.string.add_an_employee)
        NavigationScreen.ProfileDetailsScreen.route -> stringResource(id = R.string.profile_details)
        else -> {
            stringResource(R.string.app_name)
        }
    }
}


@Composable
fun currentRoute(navController: NavController): String? {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    return navBackStackEntry?.destination?.route?.substringBeforeLast("/")
}