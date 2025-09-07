package com.example.contactsapp.presentation.screens.addcontact

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.contactsapp.presentation.components.ContactForm
import com.example.contactsapp.presentation.viewmodel.ContactViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddContactScreen(
    navigateBack: () -> Unit,
    viewModel: ContactViewModel = hiltViewModel()
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Agregar Contacto") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { paddingValues ->
        ContactForm(
            modifier = Modifier.padding(paddingValues),
            onSave = { name, phone, email, address ->
                viewModel.addContact(name, phone, email, address)
                navigateBack()
            }
        )
    }
}