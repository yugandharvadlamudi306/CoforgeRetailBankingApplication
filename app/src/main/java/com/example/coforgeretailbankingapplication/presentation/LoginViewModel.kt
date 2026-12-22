package com.example.coforgeretailbankingapplication.presentation


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coforgeretailbankingapplication.domain.usecase.LoginUseCase
import com.example.coforgeretailbankingapplication.domain.usecase.ValidationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val validateLoginUseCase: ValidationUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onUsernameChange(value: String) {
        _uiState.update {
            it.copy(
                username = value,
                usernameError = null,
                loginError = null
            )
        }
    }

    fun onPasswordChange(value: String) {
        _uiState.update {
            it.copy(
                password = value,
                passwordError = null,
                loginError = null
            )
        }
    }

    fun login() {

        val currentState = _uiState.value

        // Validate inputs
        val validation = validateLoginUseCase(
            currentState.username,
            currentState.password
        )

        if (!validation.isValid) {

            _uiState.update {
                it.copy(
                    usernameError = validation.userNameValidationResult,
                    passwordError = validation.passwordValidation,
                    loginError = null
                )
            }

            return
        }

        // Start authentication
        viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    loginError = null
                )
            }

            val result = loginUseCase(
                currentState.username,
                currentState.password
            )

            result.fold(

                onSuccess = { user ->

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isLoginSuccess = true,
                            customerName = user.userName
                        )
                    }
                },

                onFailure = { error ->

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isLoginSuccess = false,
                            loginError = error.message
                                ?: "Login failed"
                        )
                    }
                }
            )
        }
    }
}