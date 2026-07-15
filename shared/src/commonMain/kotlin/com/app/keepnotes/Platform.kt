package com.app.keepnotes

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
