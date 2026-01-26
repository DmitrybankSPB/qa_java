package com.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FelineParamTest {

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 5})
    void getKittensWithParam(int count) {
        Feline feline = new Feline();
        assertEquals(count, feline.getKittens(count));
    }
}