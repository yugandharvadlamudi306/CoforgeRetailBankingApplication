package com.example.coforgeretailbankingapplication.data.remote

import com.example.coforgeretailbankingapplication.data.CustomerModel
import retrofit2.http.GET

interface CustomerServiceApi {
    @GET("users")
    suspend fun getUsers(): List<CustomerModel>
}