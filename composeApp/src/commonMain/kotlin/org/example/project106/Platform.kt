package org.example.project106

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform