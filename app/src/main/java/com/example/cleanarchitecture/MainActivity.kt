package com.example.cleanarchitecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.cleanarchitecture.data.UserDataRepositoryImpl
import com.example.cleanarchitecture.data.UserDataSource
import com.example.cleanarchitecture.domain.GetUserDataUseCase
import com.example.cleanarchitecture.presentation.HomeScreen
import com.example.cleanarchitecture.presentation.HomeViewModel
import com.example.cleanarchitecture.presentation.HomeViewModelFactory
import com.example.cleanarchitecture.ui.theme.CleanArchitectureAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CleanArchitectureAndroidTheme {
                val homeViewModel: HomeViewModel by viewModels {
                    HomeViewModelFactory(GetUserDataUseCase(UserDataRepositoryImpl(UserDataSource())))
                }
                HomeScreen(
                    homeViewModel = homeViewModel
                )
            }
        }
    }
}