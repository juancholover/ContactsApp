package com.example.contactsapp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.contactsapp.data.local.dao.ContactDao
import com.example.contactsapp.data.local.entity.ContactEntity

@Database(entities = [ContactEntity::class], version = 1, exportSchema = false)
abstract class ContactDatabase : RoomDatabase() {
    abstract fun contactDao(): ContactDao
}