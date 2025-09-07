package com.example.contactsapp.domain.repository

import com.example.contactsapp.domain.model.Contact
import kotlinx.coroutines.flow.Flow

interface ContactRepository {
    fun getContacts(): Flow<List<Contact>>
    suspend fun getContactById(id: Int): Contact?
    suspend fun addContact(contact: Contact): Long
    suspend fun updateContact(contact: Contact)
    suspend fun deleteContact(contact: Contact)
    suspend fun deleteContactById(id: Int)
}