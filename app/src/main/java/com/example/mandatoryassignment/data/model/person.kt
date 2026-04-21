package com.example.mandatoryassignment.data.model

data class Person(
    val id: Int? = null,
    val userId: String,
    val name: String,
    val birthYear: Int,
    val birthMonth: Int,
    val birthDayOfMonth: Int,
    val remarks: String? = null,
    val pictureUrl: String? = null,
    val age: Int? = null
)
