package com.example.contactsapp.data.mapper

import com.example.contactsapp.data.local.entity.ContactEntity
import com.example.contactsapp.domain.model.Contact

fun ContactEntity.toDomain(): Contact {
    return Contact(
        id = id,
        name = name,
        phone = phone,
        email = email,
        address = address
    )
}

fun Contact.toEntity(): ContactEntity {
    return ContactEntity(
        id = id,
        name = name,
        phone = phone,
        email = email,
        address = address
    )
}