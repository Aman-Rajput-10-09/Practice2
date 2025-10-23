package com.example.practice2.domain

import com.example.practice2.data.model.User
import com.example.practice2.data.repository.UserRepository
import javax.inject.Inject

class GetUserCase @Inject constructor(
    private val repository: UserRepository
){
    suspend operator fun invoke() : List<User> =  repository.getUser()
}