package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

class FelineTest {

    private final Feline feline = new Feline();

    @Test
    void eatMeat_returnsPredatorFood() throws Exception {
        List<String> food = feline.eatMeat();

        Assertions.assertEquals(
                List.of("Животные", "Птицы", "Рыба"),
                food
        );
    }

    @Test
    void getFamily_returnsFelidae() {
        String family = feline.getFamily();

        Assertions.assertEquals("Кошачьи", family);
    }

    @Test
    void getKittens_withoutArgsReturnsOne() {
        int kittens = feline.getKittens();

        Assertions.assertEquals(1, kittens);
    }

    // ✅ Параметризованный тест для getKittens(int)
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 3, 5, 10})
    void getKittens_withArgsReturnsPassedValue(int kittensCount) {
        int kittens = feline.getKittens(kittensCount);

        Assertions.assertEquals(kittensCount, kittens);
    }
}

