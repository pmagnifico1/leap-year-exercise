package com.activity;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LeapYearTest {

    @ParameterizedTest
    @CsvSource({
        "2000, true",
        "1900, false",
        "2016, true",
        "2017, false"
    })
    void identifiesLeapYears(int year, boolean expected) {
        assertEquals(expected, new LeapYear(year).isLeapYear());
    }

    @Test
    void rejectsNegativeYears() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new LeapYear(-1).isLeapYear()
        );

        assertEquals("Year cannot be negative", exception.getMessage());
    }
}
