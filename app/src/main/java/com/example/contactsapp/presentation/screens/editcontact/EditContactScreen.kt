package com.example.contactsapp.presentation.screens.editcontact

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.contactsapp.presentation.components.ContactForm
import com.example.contactsapp.presentation.viewmodel.ContactViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditContactScreen(
    contactId: Int,
    navigateBack: () -> Unit,
    viewModel: ContactViewModel = hiltViewModel()
) {
    LaunchedEffect(contactId) {
        viewModel.getContactById(contactId)
    }

    val contact by viewModel.selectedContact.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Editar Contacto") },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { paddingValues ->
        contact?.let { selectedContact ->
            ContactForm(
                modifier = Modifier.padding(paddingValues),
                contact = selectedContact,
                onSave = { name, phone, email, address ->
                    viewModel.updateContact(contactId, name, phone, email, address)
                    navigateBack()
                }
            )
        }
    }
}