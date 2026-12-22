package com.example.coforgeretailbankingapplication.di

import com.example.coforgeretailbankingapplication.domain.repository.AuthRepository
import com.example.coforgeretailbankingapplication.domain.repository.AuthRepositoryImpl
import com.example.coforgeretailbankingapplication.domain.repository.CustomerRepositoryImpl
import com.example.coforgeretailbankingapplication.domain.repository.CutomerRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        implementation: AuthRepositoryImpl
    ): AuthRepository
    @Binds
    @Singleton
    abstract fun bindCustomerRepository(
        implementation: CustomerRepositoryImpl
    ): CutomerRepository
}