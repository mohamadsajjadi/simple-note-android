package com.example.simple_note_test.data.repos

import com.example.simple_note_test.data.models.*
import com.example.simple_note_test.data.remote.NotesApi
import javax.inject.Inject

class NotesRepository @Inject constructor(private val api: NotesApi) {
    suspend fun getNotes(token: String, search: String? = null) = api.getNotes(token, search)
    suspend fun getNote(token: String, id: String) = api.getNote(token, id)
    suspend fun createNote(token: String, request: NoteCreateRequest) = api.createNote(token, request)
    suspend fun updateNote(token: String, id: String, request: NoteUpdateRequest) = api.updateNote(token, id, request)
    suspend fun deleteNote(token: String, id: String) = api.deleteNote(token, id)
}

