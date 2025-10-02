package com.mycompany.app;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;

public class CalculatorTest {

    static Calculator calc = new Calculator();

    @BeforeAll
    static void initAll() {
        System.out.println("Start all test");

    }

    @BeforeEach
    void setUp() {
        System.out.println("Init calculator before each test");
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


    @Test
    void shouldReturnSum_whenAddingPositiveNumber() {
        int result = calc.add(2, 3);
        assertEquals(5, result);
    }
    @Test
    void shouldReturnSum_whenAddingNegativeAndPositiveNumber() {
        int result = calc.add(-2, 5);
        assertEquals(3, result);
    }
    @Test
    void shouldNotReturnWrongSum() {
        int result = calc.add(5, 8);
        assertNotEquals(12, result);
    }
    @Test
    void calculatorShouldNotBeNull() {
        assertNotNull(calc, "Calculator needs to be instantiated");
    }

    @Test
    void shouldReturnDifference_whenSubtractingPositiveNumbers() {
        // Given / When
        int result = calc.subtract(3, 2);
        // Then
        assertEquals(1, result);
    }

    @Test
    void shouldReturnDifference_whenSubtractingNegativeAndPositiveNumbers() {
        int result = calc.subtract(-1, 5);
        assertEquals(-6, result);
    }

    @Test
    void shouldReturnSameNumber_whenSubtractingZero() {
        int result = calc.subtract(5, 0);
        assertEquals(5, result);
    }

    @Test
    void shouldReturnProduct_whenMultiplyingPositiveNumbers() {
        int result = calc.multiply(2, 3);
        assertEquals(6, result);
    }

    @Test
    void shouldReturnProduct_whenMultiplyingNegativeAndPositiveNumbers() {
        int result = calc.multiply(-2, 5);
        assertEquals(-10, result);
    }

    @Test
    void shouldReturnZero_whenMultiplyingByZero() {
        int result = calc.multiply(4, 0);
        assertEquals(0, result);
    }

    @Test
    void shouldReturnQuotient_whenDividingPositiveNumbers() {
        int result = calc.divide(10, 2);
        assertEquals(5, result);
    }

    @Test
    void shouldThrowException_whenDividingByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }

    @Test
    void shouldReturnPositive_whenDividingPositiveNumbers() {
        int result = calc.divide(10, 2);
        assertTrue(result > 0);
    }

    @Test
    void shouldReturnNotNegative_whenDividingPositiveNumbers() {
        int result = calc.divide(10, 2);
        assertFalse(result < 0);
    }

    @Test
    void shouldReturnPower_whenRaisingNumberToPositiveExponent() {
        int result = calc.power(2, 3);
        assertEquals(8, result);
    }

    @Test
    void shouldReturnPower_whenRaisingNegativeNumberToOddExponent() {
        int result = calc.power(-2, 5);
        assertEquals(-32, result);
    }

    @Test
    void shouldReturnOne_whenRaisingNumberToZero() {
        int result = calc.power(4, 0);
        assertEquals(1, result);
    }

    @Test
    void shouldThrowException_whenExponentIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> calc.power(2, -1));
    }


}
