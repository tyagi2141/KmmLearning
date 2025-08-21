package com.example.kmmlearning

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform