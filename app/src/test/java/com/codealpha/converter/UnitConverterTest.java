package com.codealpha.converter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class UnitConverterTest {
    @Test
    void testKmToMiles() {
        assertEquals(6.21, UnitConverter.kmToMiles(10), 0.01);
    }

    @Test
    void testCelsiusToFahrenheit() {
        assertEquals(32, UnitConverter.celsiusToFahrenheit(0), 0.01);
    }
}
