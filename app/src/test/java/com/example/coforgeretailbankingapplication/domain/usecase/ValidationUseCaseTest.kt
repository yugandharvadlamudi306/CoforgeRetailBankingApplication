package com.example.coforgeretailbankingapplication.domain.usecase

import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNull
import junit.framework.TestCase.assertTrue
import org.junit.Test

class ValidationUseCaseTest {
    class ValidateLoginUseCaseTest {

        private val useCase = ValidationUseCase()

        @Test
        fun `empty username returns validation error`() {

            val result = useCase(
                userName = "",
                password = "Password123"
            )

            assertEquals(
                "Username is required",
                result.userNameValidationResult
            )

            assertNull(result.passwordValidation)

            assertFalse(result.isValid)
        }

        @Test
        fun `empty password returns validation error`() {

            val result = useCase(
                userName = "demo",
                password = ""
            )

            assertEquals(
                "Password is required",
                result.passwordValidation
            )

            assertNull(result.userNameValidationResult)

            assertFalse(result.isValid)
        }

        @Test
        fun `valid input passes validation`() {

            val result = useCase(
                userName = "demo",
                password = "Password123"
            )

            assertNull(result.userNameValidationResult)
            assertNull(result.passwordValidation)

            assertTrue(result.isValid)
        }
    }

}