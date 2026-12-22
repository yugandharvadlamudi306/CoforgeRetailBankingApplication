package com.example.coforgeretailbankingapplication.presentation

import com.example.coforgeretailbankingapplication.data.BankModel
import com.example.coforgeretailbankingapplication.data.CustomerModel

data class HomeUiState(
    val isLoading: Boolean = false,

    val customer: CustomerModel? = null,

    val error: String? = null,

    val accounts: List<BankModel> = listOf(

        BankModel(
            accountType = "Current Account",
            maskedNumber = "**** 1234",
            balance = "4,250.00"
        ),

        BankModel(
            accountType = "Savings Account",
            maskedNumber = "**** 5678",
            balance = "1,750.00"
        ),

        BankModel(
            accountType = "Credit Card",
            maskedNumber = "**** 9012",
            balance = "1,200.00"
        )
    )
)