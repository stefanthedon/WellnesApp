package com.example.wellnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.wellnessapp.data.repository.AppointmentRepositoryImpl
import com.example.wellnessapp.data.repository.AuthRepository
import com.example.wellnessapp.data.repository.AuthRepositoryImpl
import com.example.wellnessapp.domain.usecase.BookAppointmentUseCase
import com.example.wellnessapp.domain.usecase.GetMentalHealthTipsUseCase
import com.example.wellnessapp.domain.usecase.LoginUseCase
import com.example.wellnessapp.domain.usecase.RegisterUseCase
import com.example.wellnessapp.presentation.screen.AppointmentScreen
import com.example.wellnessapp.presentation.screen.AuthScreen
import com.example.wellnessapp.presentation.screen.HomeScreen
import com.example.wellnessapp.presentation.screen.SplashScreen
import com.example.wellnessapp.presentation.viewmodel.AppointmentViewModel
import com.example.wellnessapp.presentation.viewmodel.AuthViewModel
import com.example.wellnessapp.presentation.viewmodel.HomeViewModel
import com.example.wellnessapp.presentation.viewmodel.SplashViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WellnessAppTheme {
                WellnessApp()
            }
        }
    }
}

@Composable
fun WellnessAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFF6B73FF),
            secondary = Color(0xFF9C27B0),
            tertiary = Color(0xFF00BCD4)
        ),
        content = content
    )
}

@Composable
fun WellnessApp() {
    val navController = rememberNavController()

    // Dependency injection (in real app, use DI framework like Hilt)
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
        AppointmentViewModel(
            appointmentRepository,
            bookAppointmentUseCase
        )
    }

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashScreen(
                viewModel = splashViewModel,
                onNavigateToAuth = { navController.navigate("auth") },
                onNavigateToHome = { navController.navigate("home") }
            )
        }
        composable("auth") {
            AuthScreen(
                viewModel = authViewModel,
                onNavigateToHome = { navController.navigate("home") }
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