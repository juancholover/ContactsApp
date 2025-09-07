package com.example.contactsapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.contactsapp.presentation.screens.addcontact.AddContactScreen
import com.example.contactsapp.presentation.screens.contactlist.ContactListScreen
import com.example.contactsapp.presentation.screens.editcontact.EditContactScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.ContactListScreen.route
    ) {
        composable(route = Screen.ContactListScreen.route) {
            ContactListScreen(
                navigateToAddContact = {
                    navController.navigate(Screen.AddContactScreen.route)
                },
                navigateToEditContact = { contactId ->
                    navController.navigate(Screen.EditContactScreen.createRoute(contactId))
                }
            )
        }

        composable(route = Screen.AddContactScreen.route) {
            AddContactScreen(
                navigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.EditContactScreen.route,
            arguments = listOf(
                navArgument("contactId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getInt("contactId") ?: -1
            EditContactScreen(
                contactId = contactId,
                navigateBack = { navController.popBackStack() }
            )
        }
    }
}