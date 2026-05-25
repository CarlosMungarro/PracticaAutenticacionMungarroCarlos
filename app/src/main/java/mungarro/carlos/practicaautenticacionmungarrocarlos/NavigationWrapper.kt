package mungarro.carlos.practicaautenticacionmungarrocarlos

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import mungarro.carlos.practicaautenticacionmungarrocarlos.presentation.inicial.InicialScreen
import mungarro.carlos.practicaautenticacionmungarrocarlos.presentation.login.LoginScreen
import mungarro.carlos.practicaautenticacionmungarrocarlos.presentation.signup.SignUpScreen

@Composable
fun NavigationWrapper(navHostController: NavHostController, auth: FirebaseAuth){

    NavHost(navHostController, startDestination = "inicial"){
        composable("inicial"){
            InicialScreen(
                navigationToLogin = {navHostController.navigate("login")},
                naviationToSignUp = {navHostController.navigate("signUp")}
            )
        }
        composable("Login"){
            LoginScreen(auth)
        }
        composable("signUp") {
            SignUpScreen(auth)
        }
    }

}