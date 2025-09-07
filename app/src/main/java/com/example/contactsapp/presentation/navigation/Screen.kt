package com.example.contactsapp.presentation.navigation

sealed class Screen(val route: String) {
    object ContactListScreen : Screen("contacts_list")
    object AddContactScreen : Screen("add_contact")
    object EditContactScreen : Screen("edit_contact/{contactId}") {
        fun createRoute(contactId: Int) = "edit_contact/$contactId"
    }
}