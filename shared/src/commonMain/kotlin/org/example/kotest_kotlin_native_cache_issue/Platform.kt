package org.example.kotest_kotlin_native_cache_issue

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform