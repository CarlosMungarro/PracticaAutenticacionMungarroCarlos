package mungarro.carlos.practicaautenticacionmungarrocarlos

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import mungarro.carlos.practicaautenticacionmungarrocarlos.presentation.home.HomeScreen
import mungarro.carlos.practicaautenticacionmungarrocarlos.presentation.inicial.InicialScreen
import mungarro.carlos.practicaautenticacionmungarrocarlos.presentation.login.LoginScreen
import mungarro.carlos.practicaautenticacionmungarrocarlos.presentation.signup.SignUpScreen

@Composable
fun NavigationWrapper(navHostController: NavHostController, auth: FirebaseAuth, db: FirebaseFirestore){

    val startDest = if (auth.currentUser != null) "home" else "inicial"
    NavHost(navHostController, startDestination = startDest){
        composable("inicial"){
            InicialScreen(
                navigationToLogin = {navHostController.navigate("login")},
                naviationToSignUp = {navHostController.navigate("signUp")}
            )
        }
        composable("login"){
            LoginScreen(auth){navHostController.navigate("home")}
        }
        composable("signUp") {
            SignUpScreen(auth) { navHostController.navigate("home") }
        }
        composable("home"){
            HomeScreen(auth = auth) { navHostController.navigate("inicial") }
        }
    }

}