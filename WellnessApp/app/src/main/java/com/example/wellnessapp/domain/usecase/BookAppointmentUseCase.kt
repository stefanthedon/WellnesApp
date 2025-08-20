// MainActivity.kt
package com.yourname.wellnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yourname.wellnessapp.data.repository.AppointmentRepositoryImpl
import com.yourname.wellnessapp.data.repository.AuthRepositoryImpl
import com.yourname.wellnessapp.domain.usecase.BookAppointmentUseCase
import com.yourname.wellnessapp.domain.usecase.GetMentalHealthTipsUseCase
import com.yourname.wellnessapp.domain.usecase.LoginUseCase
import com.yourname.wellnessapp.domain.usecase.RegisterUseCase
import com.yourname.wellnessapp.presentation.screen.AppointmentScreen
import com.yourname.wellnessapp.presentation.screen.AuthScreen
import com.yourname.wellnessapp.presentation.screen.HomeScreen
import com.yourname.wellnessapp.presentation.screen.SplashScreen
import com.yourname.wellnessapp.presentation.viewmodel.AppointmentViewModel
import com.yourname.wellnessapp.presentation.viewmodel.AuthViewModel
import com.yourname.wellnessapp.presentation.viewmodel.HomeViewModel
import com.yourname.wellnessapp.presentation.viewmodel.SplashViewModel
import com.yourname.wellnessapp.ui.theme.WellnessAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WellnessAppTheme {
                WellnessApp()
            }
        }
    }
}

@Composable
fun WellnessApp() {
    val navController = rememberNavController()

    // Simple dependency injection (in real app, use DI framework like Hilt)
    val authRepository = remember { AuthRepositoryImpl() }
    val appointmentRepository = remember { AppointmentRepositoryImpl() }

    val loginUseCase = remember { LoginUseCase(authRepository) }
    val registerUseCase = remember { RegisterUseCase(authRepository) }
    val bookAppointmentUseCase = remember { BookAppointmentUseCase(appointmentRepository) }
    val getMentalHealthTipsUseCase = remember { GetMentalHealthTipsUseCase() }

    val splashViewModel = remember { SplashViewModel(authRepository) }
    val authViewModel = remember { AuthViewModel(loginUseCase, registerUseCase) }
    val homeViewModel = remember { HomeViewModel(getMentalHealthTipsUseCase) }
    val appointmentViewModel = remember {
        AppointmentViewModel(appointmentRepository, bookAppointmentUseCase)
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        NavHost(
            navController = navController,
            startDestination = "splash"
        ) {
            composable("splash") {
                SplashScreen(
                    viewModel = splashViewModel,
                    onNavigateToAuth = {
                        navController.navigate("auth") {
                            popUpTo("splash") { inclusive = true }
                        }
                    },
                    onNavigateToHome = {
                        navController.navigate("home") {
                            popUpTo("splash") { inclusive = true }
                        }
                    }
                )
            }
            composable("auth") {
                AuthScreen(
                    viewModel = authViewModel,
                    onNavigateToHome = {
                        navController.navigate("home") {
                            popUpTo("auth") { inclusive = true }
                        }
                    }
                )
            }
            composable("home") {
                HomeScreen(
                    viewModel = homeViewModel,
                    onNavigateToAppointments = { navController.navigate("appointments") }
                )
            }
            composable("appointments") {
                AppointmentScreen(
                    viewModel = appointmentViewModel,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}