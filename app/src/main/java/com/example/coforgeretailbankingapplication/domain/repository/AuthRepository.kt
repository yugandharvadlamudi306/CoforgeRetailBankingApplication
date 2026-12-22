package com.example.coforgeretailbankingapplication.domain.repository

import com.example.coforgeretailbankingapplication.data.User

interface AuthRepository {

    suspend fun login(
        username: String,
        password: String
    ): Result<User>
}