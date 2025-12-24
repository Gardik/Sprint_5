package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
class CatTest {

    @Mock
    private Feline feline;   // было Predator

    @Test
    void getSound_returnsMeow() {
        Cat cat = new Cat(feline);   // передаём Feline

        String sound = cat.getSound();

        Assertions.assertEquals("Мяу", sound);
    }

    @Test
    void getFood_returnsPredatorFoodFromFeline() throws Exception {
        Mockito.when(feline.eatMeat())
                .thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Cat cat = new Cat(feline);

        List<String> food = cat.getFood();

        Assertions.assertEquals(
                List.of("Животные", "Птицы", "Рыба"),
                food
        );
        Mockito.verify(feline).eatMeat();
    }
}

