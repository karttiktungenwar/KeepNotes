package com.app.keepnotes.core.storage

import com.app.keepnotes.core.storage.StorageConstants.AUTH_TOKEN
import io.github.alexandereggers.ksecurestorage.IKSecureStorage
import io.github.alexandereggers.ksecurestorage.getString

class LocalStorage(private val kSecureStorage: IKSecureStorage) {

    fun getAuthToken(): String? = kSecureStorage.getString(AUTH_TOKEN)

    fun saveAuthToken(token: String) {
        kSecureStorage.setItem(AUTH_TOKEN, token)
    }

    fun clearAll(){
        kSecureStorage.clear()
    }
}
