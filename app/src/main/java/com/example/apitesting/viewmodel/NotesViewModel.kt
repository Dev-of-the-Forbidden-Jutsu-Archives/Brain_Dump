package com.example.apitesting.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apitesting.data.model.NoteResponse
import com.example.apitesting.domain.usecase.NotesUseCases
import com.example.apitesting.utils.UiState
import com.example.apitesting.utils.UiState.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    private val notesUseCases: NotesUseCases
) : ViewModel() {

    private val _notesState =
        MutableStateFlow<UiState<List<NoteResponse>>>(Idle)

    val notesState: StateFlow<UiState<List<NoteResponse>>> =
        _notesState


    private val _singleNoteState = MutableStateFlow<UiState<NoteResponse>>(UiState.Loading)
    val singleNoteState = _singleNoteState.asStateFlow()

    fun loadNotes() {
        viewModelScope.launch {
            _notesState.value = Loading

            try {
                val notes = notesUseCases.getNotes()
                _notesState.value = Success(notes)
            } catch (e: Exception) {
                _notesState.value =
                    Error(e.message ?: "Failed to load notes")
            }
        }
    }

    fun createNote(title: String, content: String) {
        viewModelScope.launch {
            try {
                _notesState.value = Loading
                Log.d("note","title :$title content: $content")
                notesUseCases.addNote(title, content)
                loadNotes() // refresh list
            } catch (e: Exception) {
                _notesState.value =
                    Error(e.message ?: "Failed to add note")
            }
        }
    }

    fun deleteNote(id: Int) {
        viewModelScope.launch {
            try {
                notesUseCases.deleteNote(id)
                loadNotes() // refresh list
            } catch (e: Exception) {
                _notesState.value =
                    Error(e.message ?: "Failed to delete note")
            }
        }
    }

    fun editNote(id: Int, title: String, content: String){
        viewModelScope.launch {
            try {
                notesUseCases.updateNote(id, title, content)
                loadNotes() // refresh list

            }catch (e: Exception) {
                _notesState.value =
                    Error(e.message ?: "Failed to edit note")
            }

        }
    }




    fun getonenote(id: Int) {
        viewModelScope.launch {
            // Update the SINGLE note state to Loading
            _singleNoteState.value = UiState.Loading

            try {
                // Fetch the one note from your UseCase/Repository
                val note = notesUseCases.getNote(id)

                // Pass it directly into the Success state
                _singleNoteState.value = UiState.Success(note)

            } catch (e: Exception) {
                _singleNoteState.value = UiState.Error(e.message ?: "Failed to get note")
            }
        }
    }


}