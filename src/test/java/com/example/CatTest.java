package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CatTest {

    @Mock
    Predator predator;

    @Test
    void getSoundReturnsMeow() {
        Cat cat = new Cat(predator);
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    void getFoodUsesPredator() throws Exception {
        when(predator.eatMeat()).thenReturn(List.of("Мясо"));

        Cat cat = new Cat(predator);
        assertEquals(List.of("Мясо"), cat.getFood());
    }
}
