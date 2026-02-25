package com.example.apitesting.data.model

data class NoteResponse(
    val id: Int,
    val title: String,
    val content: String,
    val created_at: String,
    val updated_at: String,
    val user: Int
)

