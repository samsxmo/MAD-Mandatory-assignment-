package com.example.mandatoryassignment.data.repository

import com.example.mandatoryassignment.data.remote.PersonService
import com.example.mandatoryassignment.data.model.Person
import javax.inject.Inject


class PersonRepository @Inject constructor(
    private val service: PersonService
) {
    suspend fun getPersons(
        userId: String? = null,
        sortBy: String? = null,
        filterName: String? = null,
        filterAge: Int? = null
    ): List<Person> {
        return service.getPersons(userId, sortBy, filterName, filterAge)
    }
    suspend fun getPersonById(id: Int): Person? {
        return service.getPersonById(id).body()
    }

    suspend fun addPerson(person: Person): Person? {
        return service.addPerson(person).body()
    }

    suspend fun updatePerson(id: Int, person: Person): Person? {
        return service.updatePerson(id, person).body()
    }

    suspend fun deletePerson(id: Int): Boolean {
        return service.deletePerson(id).isSuccessful
    }
}
