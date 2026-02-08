package com.example.tugas1_123140033

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform