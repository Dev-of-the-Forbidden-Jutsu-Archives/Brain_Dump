package com.example.apitesting.domain.usecase

import com.example.apitesting.data.model.NoteResponse
import com.example.apitesting.domain.repository.NotesRepository
import javax.inject.Inject

class GetNoteUseCase @Inject constructor(
    private val repository: NotesRepository
) {

    suspend operator fun invoke(id: Int): NoteResponse {
        return repository.getOneNotes(id)
    }
}