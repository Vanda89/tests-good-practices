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
    void initEach() {
        System.out.println("Init calculator before each test");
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
    void add() {
        assertEquals(5, calc.add(2, 3));
        assertEquals(3, calc.add(-2, 5));
        assertNotEquals(12, calc.add(5, 8));
        assertNotNull( calc, "Calculator needs to implement");
    }

    @Test
    void subtract() {
        assertEquals(1, calc.subtract(3, 2));
        assertEquals(-6, calc.subtract(-1, 5));
        assertEquals(5, calc.subtract(5, 0));
    }

    @Test
    void multiply() {
        assertEquals(6, calc.multiply(2, 3));
        assertEquals(-10, calc.multiply(-2, 5));
        assertEquals(0, calc.multiply(4, 0));
    }

    @Test
    void divide() {
        assertEquals(5, calc.divide(10, 2));
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
        assertTrue(calc.divide(10, 2) > 0);
        assertFalse(calc.divide(10, 2) < 0);
    }

    @Test
    void power() {
        assertEquals(8, calc.power(2, 3));
        assertEquals(-32, calc.power(-2, 5));
        assertEquals(1, calc.power(4, 0));
        assertThrows(IllegalArgumentException.class, () -> calc.power(2, -1));
        // fail("Voluntary test failed");
    }

}
