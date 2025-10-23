package com.example.practice2.data.network

import com.example.practice2.data.model.User
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface UserApi {

    @GET("/api/users")
    suspend fun getUsers() : List<User>

    @POST("/api/users")
    suspend fun addUser(@Body user: Map<String, String>): User
}