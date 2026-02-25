package com.example.apitesting.di



import com.example.apitesting.domain.repository.AuthRepository
import com.example.apitesting.domain.repository.NotesRepository
import com.example.apitesting.domain.usecase.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideNotesUseCases(
        repository: NotesRepository
    ): NotesUseCases {
        return NotesUseCases(
            getNotes = GetNotesUseCase(repository),
            getNote = GetNoteUseCase(repository),
            addNote = AddNoteUseCase(repository),
            updateNote = UpdateNoteUseCase(repository),
            deleteNote = DeleteNoteUseCase(repository)
        )
    }

    @Provides
    fun provideLoginUseCase(
        repository: AuthRepository
    ): LoginUseCase {
        return LoginUseCase(repository)
    }
}