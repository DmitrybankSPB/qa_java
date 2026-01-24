package com.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

class LionParamTest {

    @ParameterizedTest
    @CsvSource({
            "Самец, true",
            "Самка, false"
    })
    void testLionMane(String sex, boolean expected) throws Exception {
        Predator predator = mock(Predator.class);
        Lion lion = new Lion(sex, predator);
        assertEquals(expected, lion.doesHaveMane());
    }

    @Test
    void testInvalidSexThrowsException() {
        Predator predator = mock(Predator.class);
        assertThrows(Exception.class, () -> new Lion("Кот", predator));
    }
}
