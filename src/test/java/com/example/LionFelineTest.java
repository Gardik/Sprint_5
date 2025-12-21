package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
class LionTest {

    @Mock
    private LionFeline feline;

    @ParameterizedTest
    @CsvSource({
            "Самец, true",
            "Самка, false"
    })
    void constructor_setsManeDependingOnSex(String sex, boolean expectedHasMane) throws Exception {
        Lion lion = new Lion(sex, feline);

        Assertions.assertEquals(expectedHasMane, lion.doesHaveMane());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "Верблюд",
            "Кот",
            "",
            "  "
    })
    void constructor_throwsExceptionForInvalidSex(String sex) {
        Exception exception = Assertions.assertThrows(
                Exception.class,
                () -> new Lion(sex, feline)
        );

        Assertions.assertEquals(
                "Используйте допустимые значения пола животного - самец или самка",
                exception.getMessage()
        );
    }

    @org.junit.jupiter.api.Test
    void getKittens_returnsValueFromFeline() throws Exception {

        Mockito.when(feline.getKittens()).thenReturn(3);

        Lion lion = new Lion("Самец", feline);

        int actual = lion.getKittens();


        Assertions.assertEquals(3, actual);
        Mockito.verify(feline).getKittens();
    }

    @org.junit.jupiter.api.Test
    void getFood_returnsListFromFeline() throws Exception {

        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        Mockito.when(feline.eatMeat()).thenReturn(expectedFood);

        Lion lion = new Lion("Самка", feline);

        List<String> actual = lion.getFood();

        Assertions.assertEquals(expectedFood, actual);
        Mockito.verify(feline).eatMeat();
    }
}
