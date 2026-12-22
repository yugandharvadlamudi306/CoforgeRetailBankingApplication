package com.example.coforgeretailbankingapplication.domain.usecase

import com.example.coforgeretailbankingapplication.data.User
import com.example.coforgeretailbankingapplication.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {

    suspend operator fun invoke(
        username: String,
        password: String
    ): Result<User> {

        return repository.login(username, password)
    }
}