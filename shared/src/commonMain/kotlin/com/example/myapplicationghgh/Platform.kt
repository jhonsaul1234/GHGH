package com.example.myapplicationghgh

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform