package com.example.myapplication.data.repository

import android.net.http.HttpResponseCache
import com.example.myapplication.data.model.UserModel

interface AuthService {
    suspend fun registerUser(user: UserModel)
    suspend fun loginUser(user: UserModel)
    suspend fun resetPassword(email: String)
    suspend fun getUserProfile(user: UserModel)
    suspend fun logoutUser()

}