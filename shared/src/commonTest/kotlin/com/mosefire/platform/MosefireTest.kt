package com.mosefire.platform

import kotlin.test.Test
import kotlin.test.assertEquals

class MosefireTest {
    @Test
    fun greetingContainsName() {
        assertEquals("Hello from mosefire-kmp", Mosefire.greeting())
    }
}
