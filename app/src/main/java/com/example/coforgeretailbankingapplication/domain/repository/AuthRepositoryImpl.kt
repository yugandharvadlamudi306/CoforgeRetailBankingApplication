package com.example.coforgeretailbankingapplication.domain.repository

import com.example.coforgeretailbankingapplication.data.User
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor() : AuthRepository {

    override suspend fun login(
        username: String,
        password: String
    ): Result<User> {

        return if (
            username.trim() == "testuser" &&
            password == "Password123"
        ) {

            Result.success(
                User(
                    userName = username.trim(),
                    password = "*****"
                )
            )

        } else {

            Result.failure(
                Exception("Username or password invalid")
            )
        }
    }
}