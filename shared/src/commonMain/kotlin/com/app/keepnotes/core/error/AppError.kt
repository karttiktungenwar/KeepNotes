package com.app.keepnotes.core.error

sealed class AppError(override val message: String) : Exception(message) {
    class Network(message: String = "Network error occurred") : AppError(message)
    class NotFound(message: String = "Resource not found") : AppError(message)
    class Database(message: String = "Database error occurred") : AppError(message)
    class Storage(message: String = "Storage error occurred") : AppError(message)
    class Authentication(message: String = "Authentication failed") : AppError(message)
    class Unknown(message: String = "An unexpected error occurred") : AppError(message)
}
