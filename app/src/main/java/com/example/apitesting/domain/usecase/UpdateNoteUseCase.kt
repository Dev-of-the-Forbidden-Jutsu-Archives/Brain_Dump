package com.example.apitesting.domain.usecase

import com.example.apitesting.data.model.NoteResponse
import com.example.apitesting.domain.repository.NotesRepository
import javax.inject.Inject

class UpdateNoteUseCase @Inject constructor(
    private val repository: NotesRepository
) {

    suspend operator fun invoke(
        id: Int,
        title: String,
        content: String
    ): NoteResponse {

        return repository.updateNote(id, title, content)
    }
}