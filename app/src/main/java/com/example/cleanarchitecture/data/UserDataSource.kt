package com.example.cleanarchitecture.data

import com.example.cleanarchitecture.domain.User
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class UserDataSource {
    suspend fun fetchUserData(): Flow<User> = flow {
        delay(2000)

        emit(
            User(
                id = "Test",
                email = "test@gmail.com"
            )
        )
    }
}