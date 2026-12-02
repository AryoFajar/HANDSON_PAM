package com.itera.pam.p11.solusi

import com.itera.pam.p11.Counter
import kotlin.test.Test
import kotlin.test.assertEquals

class CounterTest {
    @Test
    fun incrementMenambahNilaiCounter() {
        // Arrange
        val counter = Counter()
        // Act
        counter.increment()
        counter.increment()
        // Assert
        assertEquals(2, counter.value.value)
    }

    @Test
    fun decrementTidakBolehMembuatNilaiDiBawahNol() {
        val counter = Counter()
        counter.decrement()
        assertEquals(0, counter.value.value)
    }

    @Test
    fun resetMengembalikanNilaiKeNol() {
        val counter = Counter()
        repeat(3) { counter.increment() }
        counter.reset()
        assertEquals(0, counter.value.value)
    }
}
