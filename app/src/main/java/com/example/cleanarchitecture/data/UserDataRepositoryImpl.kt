package com.example.cleanarchitecture.data

import com.example.cleanarchitecture.domain.User
import com.example.cleanarchitecture.domain.UserDataRepository
import kotlinx.coroutines.flow.Flow

class UserDataRepositoryImpl(private val userDataSource: UserDataSource) : UserDataRepository {
    override suspend fun fetchUserData(): Flow<User> {
        return userDataSource.fetchUserData()
    }
}