package com.example.apitesting.domain.repository

import com.example.apitesting.data.model.NoteResponse

interface NotesRepository {

    suspend fun getNotes(): List<NoteResponse>

    suspend fun addNote(title: String, content: String): NoteResponse

    suspend fun updateNote(id: Int, title: String, content: String): NoteResponse

    suspend fun deleteNote(id: Int): Unit

    suspend fun getOneNotes(id: Int): NoteResponse


}

