package com.example.apitesting.data.repository

import com.example.apitesting.data.model.NoteResponse
import com.example.apitesting.data.model.NotesRequest
import com.example.apitesting.data.remote.ApiService
import com.example.apitesting.domain.repository.AuthRepository
import com.example.apitesting.domain.repository.NotesRepository
import javax.inject.Inject

class NotesRepositoryImpl @Inject constructor(
    private val api: ApiService
): NotesRepository {
    override suspend fun getNotes(): List<NoteResponse> {
        return api.getNotes(
        )
    }

    override suspend fun addNote(
        title: String,
        content: String
    ): NoteResponse {
        return api.addNote(NotesRequest(title,content))
    }

    override suspend fun updateNote(
        id: Int,
        title: String,
        content: String
    ): NoteResponse {
       return api.updateNote( id,NotesRequest(title,content))
    }

    override suspend fun deleteNote(id: Int): Unit {
        return api.deleteNote(id)
    }

    override suspend fun getOneNotes(id: Int): NoteResponse {
        return api.getOneNotes(id)
    }


}