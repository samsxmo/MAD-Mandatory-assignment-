package com.example.mandatoryassignment.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mandatoryassignment.ui.auth.LoginScreen
import com.example.mandatoryassignment.ui.auth.RegisterScreen
import com.example.mandatoryassignment.ui.auth.AuthViewModel
import com.example.mandatoryassignment.ui.persons.*
import org.koin.androidx.compose.koinViewModel

@Composable
fun AppNavGraph(navController: NavHostController = rememberNavController()) {

    NavHost(navController = navController, startDestination = Routes.Login.route) {


        composable(Routes.Login.route) {

            val authVM: AuthViewModel = koinViewModel()

            LoginScreen(
                navController = navController,
                authViewModel = authVM
            )
        }


        composable(Routes.Register.route) {

            RegisterScreen(
                navController = navController

            )
        }

        composable(Routes.Menu.route) {
            val pViewModel: PersonsViewModel = koinViewModel()
            val aViewModel: AuthViewModel = koinViewModel()

            MenuScreen(
                navController = navController,
                viewModel = pViewModel,
                authViewModel = aViewModel
            )
        }


        composable(Routes.AddPerson.route) {
            val pViewModel: PersonsViewModel = koinViewModel()
            AddScreen(navController = navController, viewModel = pViewModel)
        }


        composable(Routes.EditPerson.route) { backStackEntry ->
            val pViewModel: PersonsViewModel = koinViewModel()
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull()
            if (id != null) {
                EditScreen(navController = navController, viewModel = pViewModel, personId = id)
            }
        }


        composable(Routes.Profile.route) {
            ProfilScreen(navController = navController)
        }
    }
}