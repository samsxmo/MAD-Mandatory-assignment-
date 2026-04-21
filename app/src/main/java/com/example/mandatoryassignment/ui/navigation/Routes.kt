package com.example.mandatoryassignment.ui.navigation

sealed class Routes(val route: String) {
    object Login : Routes ("login")
    object Register : Routes("register")
    object Menu : Routes("menu")
    object AddPerson : Routes("add_person")
    object EditPerson : Routes("edit_person/{id}") {
        fun createRoute(id: Int?) = "edit_person/$id"
    }
    object PersonDetail : Routes("person_detail/{id}") {
        fun createRoute(id: Int) = "person_detail/$id"
    }
    object Profile : Routes("profile")
}
