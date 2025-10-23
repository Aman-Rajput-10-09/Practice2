package com.example.practice2.di

import com.example.practice2.data.network.UserApi
import com.example.practice2.data.repository.UserRepository
import com.example.practice2.data.repository.UserRepositoryImpl
import com.example.practice2.domain.AddUserUseCase
import com.example.practice2.domain.GetUserCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UserDi {

    @Provides
    fun provideUserRepository(api: UserApi) : UserRepository = UserRepositoryImpl(api)

    @Provides
    fun getUserUseCase( repository: UserRepository) = GetUserCase(repository)

    @Provides
    fun addUserUseCase( repository: UserRepository) = AddUserUseCase(repository)
}