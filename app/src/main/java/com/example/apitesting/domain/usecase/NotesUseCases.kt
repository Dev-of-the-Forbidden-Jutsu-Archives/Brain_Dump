package com.example.apitesting.domain.usecase

data class NotesUseCases(
    val getNotes: GetNotesUseCase,
    val getNote: GetNoteUseCase,
    val addNote: AddNoteUseCase,
    val updateNote: UpdateNoteUseCase,
    val deleteNote: DeleteNoteUseCase
)
