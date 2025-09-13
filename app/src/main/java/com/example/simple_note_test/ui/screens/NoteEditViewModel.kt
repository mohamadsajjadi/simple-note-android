package com.example.simple_note_test.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simple_note_test.data.models.NoteCreateRequest
import com.example.simple_note_test.data.models.NoteUpdateRequest
import com.example.simple_note_test.data.repos.NotesRepository
import com.example.simple_note_test.util.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteEditViewModel @Inject constructor(private val notesRepository: NotesRepository) : ViewModel() {
    private val _editState = MutableStateFlow<NetworkResult<Unit>>(NetworkResult.Loading)
    val editState: StateFlow<NetworkResult<Unit>> = _editState

    fun createNote(token: String, title: String, content: String) {
        viewModelScope.launch {
            _editState.value = NetworkResult.Loading
            try {
                notesRepository.createNote(token, NoteCreateRequest(title, content))
                _editState.value = NetworkResult.Success(Unit)
            } catch (e: Exception) {
                _editState.value = NetworkResult.Error(e.message ?: "Unknown error")
            }
        }
    }
    fun updateNote(token: String, id: String, title: String, content: String) {
        viewModelScope.launch {
            _editState.value = NetworkResult.Loading
            try {
                notesRepository.updateNote(token, id, NoteUpdateRequest(title, content))
                _editState.value = NetworkResult.Success(Unit)
            } catch (e: Exception) {
                _editState.value = NetworkResult.Error(e.message ?: "Unknown error")
            }
        }
    }
}

