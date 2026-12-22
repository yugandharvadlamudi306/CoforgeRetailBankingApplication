package com.example.coforgeretailbankingapplication.domain.repository

import com.example.coforgeretailbankingapplication.data.CustomerModel

interface CutomerRepository {
    suspend fun getCustomer(): CustomerModel
}