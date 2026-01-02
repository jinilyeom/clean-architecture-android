package com.example.cleanarchitecture.domain

import kotlinx.coroutines.flow.Flow

class GetUserDataUseCase(private val userDataRepository: UserDataRepository) {
    suspend operator fun invoke(): Flow<User> {
        return userDataRepository.fetchUserData()
    }
}