package com.example.cleanarchitecture.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.cleanarchitecture.domain.GetUserDataUseCase
import com.example.cleanarchitecture.domain.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(private val getUserDataUseCase: GetUserDataUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(User())
    val uiState: StateFlow<User> = _uiState.asStateFlow()

    fun fetchUserData() {
        viewModelScope.launch {
            getUserDataUseCase().collect { data ->
                _uiState.update {
                    User(data.id, data.email)
                }
            }
        }
    }
}

class HomeViewModelFactory(private val getUserDataUseCase: GetUserDataUseCase) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            return HomeViewModel(getUserDataUseCase) as T
        }
        throw IllegalArgumentException("ViewModel class not found")
    }
}