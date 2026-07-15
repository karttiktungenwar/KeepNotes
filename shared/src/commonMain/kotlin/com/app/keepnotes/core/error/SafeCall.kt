package com.app.keepnotes.core.error

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.http.HttpStatusCode

suspend fun <T> safeApiCall(block: suspend () -> T): Result<T> {
    return try {
        Result.Success(block())
    } catch (e: ClientRequestException) {
        when (e.response.status) {
            HttpStatusCode.Unauthorized -> Result.Error(AppError.Authentication("Unauthorized access"))
            HttpStatusCode.NotFound -> Result.Error(AppError.NotFound("Resource not found"))
            HttpStatusCode.BadRequest -> Result.Error(AppError.Unknown("Invalid request"))
            else -> Result.Error(AppError.Network("Network error: ${e.message}"))
        }
    } catch (e: ServerResponseException) {
        Result.Error(AppError.Network("Server error: ${e.message}"))
    } catch (e: Exception) {
        Result.Error(AppError.Unknown(e.message ?: "Unknown network error"))
    }
}

suspend fun <T> safeDbCall(block: suspend () -> T): Result<T> {
    return try {
        Result.Success(block())
    } catch (e: Exception) {
        Result.Error(AppError.Database(e.message ?: "Database operation failed"))
    }
}

fun <T> safeStorageCall(block: () -> T): Result<T> {
    return try {
        Result.Success(block())
    } catch (e: Exception) {
        Result.Error(AppError.Storage(e.message ?: "Storage operation failed"))
    }
}
