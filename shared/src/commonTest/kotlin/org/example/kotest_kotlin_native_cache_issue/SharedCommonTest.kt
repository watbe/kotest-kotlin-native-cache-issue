package org.example.kotest_kotlin_native_cache_issue

import io.kotest.property.Arb
import io.kotest.property.arbitrary.next
import io.kotest.property.kotlinx.datetime.date
import io.kotest.property.kotlinx.datetime.instant
import kotlin.test.Test
import kotlin.test.assertEquals

class SharedCommonTest {

    @Test
    fun example() {
        assertEquals(3, 1 + 2)
    }

    @Test
    fun kotestKotlinCompilationIssue() {
        Arb.date().next()
    }
}