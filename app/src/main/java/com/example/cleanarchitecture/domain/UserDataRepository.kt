package com.example.cleanarchitecture.domain

import kotlinx.coroutines.flow.Flow

interface UserDataRepository {
    suspend fun fetchUserData(): Flow<User>
}