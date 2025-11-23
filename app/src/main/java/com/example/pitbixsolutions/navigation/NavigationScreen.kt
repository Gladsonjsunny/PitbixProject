package com.example.pitbixsolutions.navigation

sealed class NavigationScreen(
    val route: String,
    val icon: Int,
    val title: String
){

    data object LoginScreen : NavigationScreen("login_screen_route",0,"Login Screen")
    data object RegistrationScreen : NavigationScreen("registration_screen_route",0,"Registration")
    data object EmployeesScreen : NavigationScreen("employees_screen_route",0,"Employees")
    data object AddEmployeesScreen : NavigationScreen("add_employees_screen_route",0,"Add an employee")
    data object ProfileDetailsScreen : NavigationScreen("profile_screen_route/{profileId}",0,"Profile Details"){
        fun passArgs(profileId: String):String{
            return "profile_screen_route/$profileId"
        }
    }
}