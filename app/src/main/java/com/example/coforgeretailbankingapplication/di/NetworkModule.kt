package com.example.coforgeretailbankingapplication.di

import androidx.core.os.BuildCompat
import com.example.coforgeretailbankingapplication.BuildConfig
import com.example.coforgeretailbankingapplication.data.remote.CustomerServiceApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {

        return Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideCustomerApi(
        retrofit: Retrofit
    ): CustomerServiceApi {

        return retrofit.create(CustomerServiceApi::class.java)
    }
}