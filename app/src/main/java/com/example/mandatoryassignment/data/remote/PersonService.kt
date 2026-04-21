package com.example.mandatoryassignment.data.remote

import com.example.mandatoryassignment.data.model.Person
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query
interface PersonService {

    @GET("persons")
    suspend fun getPersons(
        @Query("userId") userId: String? = null,
        @Query("sortBy") sortBy: String? = null,
        @Query("filterName") filterName: String? = null,
        @Query("filterAge") filterAge: Int? = null
    ): List<Person>

    @GET("persons/{id}")
    suspend fun getPersonById(@Path("id") id: Int): Response<Person>

    @POST("persons")
    suspend fun addPerson(@Body person: Person): Response<Person>

    @PUT("persons/{id}")
    suspend fun updatePerson(
        @Path("id") id: Int,
        @Body person: Person
    ): Response<Person>

    @DELETE("persons/{id}")
    suspend fun deletePerson(@Path("id") id: Int): Response<Unit>
}

