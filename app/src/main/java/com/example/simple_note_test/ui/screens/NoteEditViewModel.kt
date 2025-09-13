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

    fun createNote(title: String, description: String) {
        viewModelScope.launch {
            _editState.value = NetworkResult.Loading
            try {
                notesRepository.createNote(NoteCreateRequest(title, description))
                _editState.value = NetworkResult.Success(Unit)
            } catch (e: Exception) {
                _editState.value = NetworkResult.Error(e.message ?: "Unknown error")
            }
        }
    }
    fun updateNote(id: String, title: String, description: String) {
        viewModelScope.launch {
            _editState.value = NetworkResult.Loading
            try {
                notesRepository.updateNote(id, NoteUpdateRequest(title, description))
                _editState.value = NetworkResult.Success(Unit)
            } catch (e: Exception) {
                _editState.value = NetworkResult.Error(e.message ?: "Unknown error")
            }
        }
    }
}
