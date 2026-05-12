package com.trungdung.lab8.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun HomeScreen(navController: NavController){

    val firebaseAuth = FirebaseAuth.getInstance()

    Box(
        modifier = Modifier.fillMaxSize(),

        contentAlignment = Alignment.Center
    ){

        Button(

            onClick = {

                firebaseAuth.signOut()

                navController.navigate(
                    Screen.Signin.rout
                )
            }

        ) {

            Text("Sign Out")
        }
    }
}