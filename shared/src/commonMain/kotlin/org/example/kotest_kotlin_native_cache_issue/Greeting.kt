package org.example.kotest_kotlin_native_cache_issue

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return sayHello(platform.name)
    }
}