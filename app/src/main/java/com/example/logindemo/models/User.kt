package com.example.logindemo.models

data class User(
    val id: Int = 0,
    val email: String,
    val password: String,
    val username: String = "用户"
)