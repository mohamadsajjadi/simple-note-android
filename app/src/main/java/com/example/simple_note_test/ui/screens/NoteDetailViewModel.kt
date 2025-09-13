package com.example.simple_note_test.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simple_note_test.data.repos.NotesRepository
import com.example.simple_note_test.util.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteDetailViewModel @Inject constructor(private val notesRepository: NotesRepository) : ViewModel() {
    private val _noteState = MutableStateFlow<NetworkResult<Unit>>(NetworkResult.Loading)
    val noteState: StateFlow<NetworkResult<Unit>> = _noteState

    fun loadNote(token: String, id: String) {
        viewModelScope.launch {
            _noteState.value = NetworkResult.Loading
            try {
                notesRepository.getNote(token, id)
                _noteState.value = NetworkResult.Success(Unit)
            } catch (e: Exception) {
                _noteState.value = NetworkResult.Error(e.message ?: "Unknown error")
            }
        }
    }
}

