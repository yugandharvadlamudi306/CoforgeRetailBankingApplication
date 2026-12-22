package com.example.coforgeretailbankingapplication.domain.repository

import com.example.coforgeretailbankingapplication.data.CustomerModel
import com.example.coforgeretailbankingapplication.data.remote.CustomerServiceApi
import javax.inject.Inject

class CustomerRepositoryImpl @Inject constructor(val customerApiServie: CustomerServiceApi):
    CutomerRepository {
    override suspend fun getCustomer(): CustomerModel {
        val users = customerApiServie.getUsers()

        val user = users.firstOrNull()
            ?: throw Exception("No customer information found.")

        return CustomerModel(
            id = user.id,
            name = user.name,
            username = user.username,
            email = user.email
        )
    }
}