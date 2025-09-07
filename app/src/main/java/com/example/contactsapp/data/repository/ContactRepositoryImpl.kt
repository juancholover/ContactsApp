package com.example.contactsapp.data.repository

import com.example.contactsapp.data.local.dao.ContactDao
import com.example.contactsapp.data.mapper.toDomain
import com.example.contactsapp.data.mapper.toEntity
import com.example.contactsapp.domain.model.Contact
import com.example.contactsapp.domain.repository.ContactRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ContactRepositoryImpl @Inject constructor(
    private val contactDao: ContactDao
) : ContactRepository {

    override fun getContacts(): Flow<List<Contact>> {
        return contactDao.getAllContacts().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getContactById(id: Int): Contact? {
        return contactDao.getContactById(id)?.toDomain()
    }

    override suspend fun addContact(contact: Contact): Long {
        return contactDao.insertContact(contact.toEntity())
    }

    override suspend fun updateContact(contact: Contact) {
        contactDao.updateContact(contact.toEntity())
    }

    override suspend fun deleteContact(contact: Contact) {
        contactDao.deleteContact(contact.toEntity())
    }

    override suspend fun deleteContactById(id: Int) {
        contactDao.deleteContactById(id)
    }
}