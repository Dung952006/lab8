package com.trungdung.lab8.screen

sealed class Screen(val rout:String){

    object Signin : Screen("signin")

    object Signup : Screen("signup")

    object Home : Screen("home")
}