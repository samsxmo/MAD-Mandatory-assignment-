package com.example.mandatoryassignment.ui.persons

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mandatoryassignment.data.model.Person
import com.example.mandatoryassignment.data.repository.PersonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PersonsViewModel(
    private val repository: PersonRepository
) : ViewModel() {

    private val _persons = MutableStateFlow<List<Person>>(emptyList())
    val persons: StateFlow<List<Person>> = _persons

    private val _selectedPerson = MutableStateFlow<Person?>(null)
    val selectedPerson: StateFlow<Person?> = _selectedPerson

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error


    fun loadPersons(sortBy: String? = null, filterName: String? = null) {
        viewModelScope.launch {
            try {
                _loading.value = true
                _error.value = null


                _persons.value = repository.getPersons(
                    sortBy = sortBy,
                    filterName = filterName
                )
            } catch (e: Exception) {

                Log.e("PersonsViewModel", "Fejl ved hentning af liste", e)
                _error.value = "Kunne ikke hente personer: ${e.localizedMessage}"
            } finally {
                _loading.value = false
            }
        }
    }

    fun loadPersonById(id: Int) {
        viewModelScope.launch {
            try {
                _loading.value = true
                _selectedPerson.value = repository.getPersonById(id)
            } catch (e: Exception) {
                Log.e("PersonsViewModel", "Fejl ved hentning af person $id", e)
                _error.value = "Kunne ikke hente personen"
            } finally {
                _loading.value = false
            }
        }
    }

    fun addPerson(person: Person) {
        viewModelScope.launch {
            try {
                repository.addPerson(person)
                loadPersons()
            } catch (e: Exception) {
                Log.e("PersonsViewModel", "Fejl ved tilføjelse", e)
                _error.value = "Kunne ikke tilføje personen"
            }
        }
    }

    fun updatePerson(id: Int, person: Person) {
        viewModelScope.launch {
            try {
                repository.updatePerson(id, person)
                loadPersons()
            } catch (e: Exception) {
                Log.e("PersonsViewModel", "Fejl ved opdatering", e)
                _error.value = "Kunne ikke opdatere personen"
            }
        }
    }

    fun deletePerson(id: Int) {
        viewModelScope.launch {
            try {
                repository.deletePerson(id)
                loadPersons()
            } catch (e: Exception) {
                Log.e("PersonsViewModel", "Fejl ved sletning", e)
                _error.value = "Kunne ikke slette personen"
            }
        }
    }
}