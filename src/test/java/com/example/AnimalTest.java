package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class AnimalTest {

    private final Animal animal = new Animal();

    @Test
    void getFood_returnsHerbivoreFoodForHerbivore() throws Exception {
        List<String> food = animal.getFood("Травоядное");

        Assertions.assertEquals(
                List.of("Трава", "Различные растения"),
                food
        );
    }

    @Test
    void getFood_returnsPredatorFoodForPredator() throws Exception {
        List<String> food = animal.getFood("Хищник");

        Assertions.assertEquals(
                List.of("Животные", "Птицы", "Рыба"),
                food
        );
    }

    @Test
    void getFood_throwsExceptionForUnknownKind() {
        Exception exception = Assertions.assertThrows(
                Exception.class,
                () -> animal.getFood("Неизвестный вид")
        );

        Assertions.assertEquals(
                "Неизвестный вид животного, используйте значение Травоядное или Хищник",
                exception.getMessage()
        );
    }

    @Test
    void getFamily_returnsExpectedString() {
        String family = animal.getFamily();

        Assertions.assertEquals(
                "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи",
                family
        );
    }
}
