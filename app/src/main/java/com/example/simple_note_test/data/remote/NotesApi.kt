package com.example.simple_note_test.data.remote

import com.example.simple_note_test.data.models.*
import retrofit2.http.*

interface NotesApi {
    @GET("api/notes/")
    suspend fun getNotes(@Header("Authorization") token: String, @Query("search") search: String? = null): NotesListResponse

    @GET("api/notes/{id}/")
    suspend fun getNote(@Header("Authorization") token: String, @Path("id") id: String): NoteResponse

    @POST("api/notes/")
    suspend fun createNote(@Header("Authorization") token: String, @Body request: NoteCreateRequest): NoteResponse

    @PUT("api/notes/{id}/")
    suspend fun updateNote(@Header("Authorization") token: String, @Path("id") id: String, @Body request: NoteUpdateRequest): NoteResponse

    @DELETE("api/notes/{id}/")
    suspend fun deleteNote(@Header("Authorization") token: String, @Path("id") id: String): BaseResponse
}

