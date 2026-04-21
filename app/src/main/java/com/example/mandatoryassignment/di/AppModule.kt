package com.example.mandatoryassignment.di

import com.example.mandatoryassignment.data.remote.PersonService
import com.example.mandatoryassignment.data.repository.PersonRepository
import com.example.mandatoryassignment.ui.auth.AuthViewModel
import com.example.mandatoryassignment.ui.persons.PersonsViewModel
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.Dispatchers
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val appModules = module {


    single { FirebaseAuth.getInstance() }


    single { PersonRepository(get()) }


    single { Dispatchers.IO }


    viewModel { PersonsViewModel(get()) }


    viewModel { AuthViewModel(get()) }


    single {
        Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())

            .baseUrl("https://birthdaysrest.azurewebsites.net/api/")
            .build()
    }


    single { get<Retrofit>().create(PersonService::class.java) }
}