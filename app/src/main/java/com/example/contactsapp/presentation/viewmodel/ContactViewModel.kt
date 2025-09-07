package com.example.contactsapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.contactsapp.domain.model.Contact
import com.example.contactsapp.domain.usecase.AddContactUseCase
import com.example.contactsapp.domain.usecase.DeleteContactUseCase
import com.example.contactsapp.domain.usecase.GetContactUseCase
import com.example.contactsapp.domain.usecase.GetContactsUseCase
import com.example.contactsapp.domain.usecase.UpdateContactUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactViewModel @Inject constructor(
    private val getContactsUseCase: GetContactsUseCase,
    private val getContactUseCase: GetContactUseCase,
    private val addContactUseCase: AddContactUseCase,
    private val updateContactUseCase: UpdateContactUseCase,
    private val deleteContactUseCase: DeleteContactUseCase
) : ViewModel() {

    val contacts = getContactsUseCase()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    private val _selectedContact = MutableStateFlow<Contact?>(null)
    val selectedContact: StateFlow<Contact?> = _selectedContact.asStateFlow()

    fun getContactById(id: Int) {
        viewModelScope.launch {
            _selectedContact.value = getContactUseCase(id)
        }
    }

    fun addContact(name: String, phone: String, email: String, address: String) {
        viewModelScope.launch {
            val contact = Contact(
                name = name,
                phone = phone,
                email = email,
                address = address
            )
            addContactUseCase(contact)
        }
    }

    fun updateContact(id: Int, name: String, phone: String, email: String, address: String) {
        viewModelScope.launch {
            val contact = Contact(
                id = id,
                name = name,
                phone = phone,
                email = email,
                address = address
            )
            updateContactUseCase(contact)
        }
    }

    fun deleteContact(contact: Contact) {
        viewModelScope.launch {
            deleteContactUseCase(contact)
        }
    }
}