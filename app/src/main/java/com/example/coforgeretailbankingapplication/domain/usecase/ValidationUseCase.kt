package com.example.coforgeretailbankingapplication.domain.usecase

import javax.inject.Inject

data class LoginResult(
    var userNameValidationResult: String? = null,
    val passwordValidation: String? = null
) {
    val isValid: Boolean
        get() {
            return userNameValidationResult == null && passwordValidation == null
        }
}

class ValidationUseCase @Inject constructor() {
    operator fun invoke(userName: String, password: String): LoginResult {
        return LoginResult(
            if (userName.isBlank()) {
                "UserName should not be empty"
            } else null, passwordValidation = if (password.isBlank()) {
                "Password should not be empty"
            } else
                null
        )

    }

}