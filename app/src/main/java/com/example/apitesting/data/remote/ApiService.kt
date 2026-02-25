package com.example.apitesting.data.remote

import com.example.apitesting.data.model.LoginRequestDto
import com.example.apitesting.data.model.LoginResponseDto
import com.example.apitesting.data.model.NoteResponse
import com.example.apitesting.data.model.NotesRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @POST("account/token/")
    suspend fun login(
        @Body request: LoginRequestDto
    ): LoginResponseDto

    @GET("notes/")
    suspend fun getNotes(
    ): List<NoteResponse>

    @GET("notes/{id}/")
    suspend fun getOneNotes(
        @Path("id") id: Int
    ): NoteResponse


    @POST("notes/")
    suspend fun addNote(

        @Body request: NotesRequest
    ): NoteResponse



    @PUT("notes/{id}/")
    suspend fun updateNote(

        @Path("id") id: Int,
        @Body request: NotesRequest
    ): NoteResponse


    @DELETE("notes/{id}/")
    suspend fun deleteNote(
        @Path("id")id:Int
    ): Unit




}





//    @POST()
//    suspend fun register(
//        @Body request: LoginRequestDto
//    ):RegisterResponseDto


//}