package com.example.medreminder..ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.medreminder.Screen.Authscreen
import com.example.medreminder.Screen.Loginscreen
import com.example.medreminder.Screen.SignUpscreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier){

    val navController = rememberNavController()

    NavHost(navController = navController ,startDestination = "auth"){

        composable ("auth"){
            Authscreen(modifier, navController)
        }

        composable ("Login"){
            Loginscreen(modifier)
        }

        composable ("SignUP"){
            SignUpscreen(modifier)
        }


    }
}


