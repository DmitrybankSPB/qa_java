package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static  org.mockito.Mockito.mock;
import static  org.mockito.Mockito.verify;
import static  org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LionTest {

    @Mock
    Feline feline;

    @Test
    void invalidSexThrowsException() {
        Exception exception = assertThrows(
                Exception.class,
                () -> new Lion("Другое", feline)
        );

        assertTrue(exception.getMessage().contains("Используйте допустимые значения"));
    }

    @Test
    void getFoodCallsPredator() throws Exception {
        when(feline.eatMeat()).thenReturn(List.of("Животные"));

        Lion lion = new Lion("Самец", feline);
        List<String> food = lion.getFood();

        assertEquals(List.of("Животные"), food);
        verify(feline).eatMeat();
    }


    @Test
    void getKittensReturnsOne() throws Exception {
        Feline feline = mock(Feline.class);
        Lion lion = new Lion("Самец", feline);
        assertEquals(1, lion.getKittens());
    }

}
