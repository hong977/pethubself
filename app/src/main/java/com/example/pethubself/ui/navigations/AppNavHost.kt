package com.example.pethubself.ui.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pethubself.ui.authentication.login.LoginScreen
import com.example.pethubself.ui.authentication.login.LoginScreenVer

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Routes.LOGIN
){
    NavHost(
        navController = navController,
        startDestination = startDestination
    ){
        composable(Routes.LOGIN){
            LoginScreen()
        }
    }
}