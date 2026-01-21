package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LionTest {

    @Mock
    Predator predator;

    @Test
    void maleLionHasMane() throws Exception {
        Lion lion = new Lion("Самец", predator);

        assertTrue(lion.doesHaveMane());
    }

    @Test
    void femaleLionHasNoMane() throws Exception {
        Lion lion = new Lion("Самка", predator);

        assertFalse(lion.doesHaveMane());
    }

    @Test
    void invalidSexThrowsException() {
        Exception exception = assertThrows(
                Exception.class,
                () -> new Lion("Другое", predator)
        );

        assertTrue(exception.getMessage().contains("Используйте допустимые значения"));
    }

    @Test
    void getFoodCallsPredator() throws Exception {
        when(predator.eatMeat()).thenReturn(List.of("Животные"));

        Lion lion = new Lion("Самец", predator);
        List<String> food = lion.getFood();

        assertEquals(List.of("Животные"), food);
        verify(predator).eatMeat();
    }


    @Test
    void getKittensReturnsOne() throws Exception {
        Predator predator = mock(Predator.class);
        Lion lion = new Lion("Самец", predator);
        assertEquals(1, lion.getKittens());
    }
    @Test
    void testLion() throws Exception {
        Predator predator = mock(Predator.class);
        Lion lion = new Lion("Самец", predator);

        assertTrue(lion.doesHaveMane());
    }

}
