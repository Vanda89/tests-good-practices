package com.mycompany.app;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorParamTest {

    static Calculator calc = new Calculator();


    @BeforeAll
    static void initAll() {
        System.out.println("Start all test");

    }

    @BeforeEach
    void setUp() {
        System.out.println("Init calc before each test");
        // Given
        calc = new Calculator();
    }

    @AfterEach
    void cleanUp() {
        System.out.println("End of a test");

    }

    @AfterAll
    static void cleanUpAll() {
        System.out.println("End of all tests");
    }


    /**
     * One parameter
     * @param number
     */
    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, 8, 10})
    void shouldReturnEvenResult_whenMultiplyingByTwo(int number) {
        int result = calc.multiply(number, 2) % 2;
        assertEquals(0, calc.multiply(number, 2) % 2);
    }

    /**
     * Several parameters
     * @param a
     * @param b
     * @param expected
     */
    @ParameterizedTest
    @CsvSource({ "5,3,2", "10,4,6", "7,7,0" })
    void shouldReturnExpectedResult_whenSubtracting(int a, int b, int expected) {
        assertEquals(expected, calc.subtract(a, b));
    }
}
