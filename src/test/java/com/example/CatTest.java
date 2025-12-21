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
    private Feline feline;   // мок зависимости

    @Test
    void getSound_returnsMeow() {
        Cat cat = new Cat(feline);     // передаём мок

        String sound = cat.getSound();

        Assertions.assertEquals("Мяу", sound);
    }

    @Test
    void getFood_returnsPredatorFood() throws Exception {
        Mockito.when(feline.eatMeat())
                .thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Cat cat = new Cat(feline);     // передаём мок

        List<String> food = cat.getFood();

        Assertions.assertEquals(
                List.of("Животные", "Птицы", "Рыба"),
                food
        );
        Mockito.verify(feline).eatMeat();
    }
}

