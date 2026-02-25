package com.example.apitesting.domain.usecase

import com.example.apitesting.data.model.NoteResponse
import com.example.apitesting.domain.repository.NotesRepository
import javax.inject.Inject

class AddNoteUseCase @Inject constructor(
    private val repository: NotesRepository
) {

    suspend operator fun invoke(
        title: String,
        content: String
    ): NoteResponse {

        return repository.addNote(title, content)
    }
}