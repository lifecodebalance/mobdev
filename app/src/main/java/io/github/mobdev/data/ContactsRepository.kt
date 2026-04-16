package io.github.mobdev.data

import android.content.Context
import android.provider.ContactsContract
import android.util.Log
import androidx.core.database.getStringOrNull

class ContactsRepository(private val context: Context) {

    fun getContacts(): List<Contact> {
        val list = mutableListOf<Contact>()

        val cursor = context.contentResolver.query(
            ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
            null,
            null,
            null,
            null
        )

        cursor?.use {
            val nameIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
            val phoneIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)

            while (it.moveToNext()) {
                list.add(
                    Contact(
                        name = it.getString(nameIndex),
                        phone = it.getStringOrNull(phoneIndex),
                    )
                )
            }
        }

        Log.d("ContactsRepository", list.toString())
        return list
    }
}
