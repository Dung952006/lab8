package com.trungdung.lab8.screen

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun SignUpScreen(navController: NavController){

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    val context = LocalContext.current

    val firebaseAuth = FirebaseAuth.getInstance()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){

        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "SIGN UP",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                },
                label = {
                    Text("Email")
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                },
                label = {
                    Text("Password")
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {

                    if(email.isNotEmpty() &&
                        password.isNotEmpty()){

                        firebaseAuth
                            .createUserWithEmailAndPassword(
                                email,
                                password
                            )
                            .addOnCompleteListener {

                                if(it.isSuccessful){

                                    Toast.makeText(
                                        context,
                                        "Dang ky thanh cong",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    navController.navigate(
                                        Screen.Signin.rout
                                    )

                                }else{

                                    Toast.makeText(
                                        context,
                                        it.exception.toString(),
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }

                    }else{

                        Toast.makeText(
                            context,
                            "Khong duoc de trong",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            ) {

                Text("Register")
            }

            Spacer(modifier = Modifier.height(10.dp))

            TextButton(
                onClick = {

                    navController.navigate(
                        Screen.Signin.rout
                    )
                }
            ) {

                Text("Da co tai khoan? Dang nhap")
            }
        }
    }
}