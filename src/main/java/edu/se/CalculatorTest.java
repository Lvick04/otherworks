package edu.se;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;



class CalculatorTest {

    @Test
    @DisplayName("add(): add two numbers")
    void add() {
        assertAll(
                () -> assertEquals(2, Calculator.add(1, 1)),
                () -> assertEquals(2, Calculator.add(2, 0)),
                () -> assertEquals(-1, Calculator.add(2, -3))
        );
    }

    @Test
    void multiply() {
        assertAll(
                () -> assertEquals(1, Calculator.multiply(1, 1)),
                () -> assertEquals(0, Calculator.multiply(2, 0)),
                () -> assertEquals(-6, Calculator.multiply(2, -3))
        );
    }
    @Test
    @DisplayName("multiply(): multiply -3.0 and 0.0")
    void multiplyWithZero() {
        assertEquals(0.0, Calculator.multiply(-3.0, 0.0));
    }
    @Test
    @DisplayName("sqrt(): square root of a number")
    void sqrt() {
        assertEquals(4.0, Calculator.sqrt(16.0), 0.0001);
    }
    @Test
    @DisplayName("add(): add two ints")
    void addInts() {
        assertEquals(5, Calculator.add(2, 3));
    }

    @Test
    @DisplayName("multiply(): multiply two ints")
    void multiplyInts() {
        assertEquals(6, Calculator.multiply(2, 3));
    }
    @Test
    @DisplayName("divide(): divide two numbers")
    void divide() {
        assertEquals(2.0, Calculator.divide(6.0, 3.0), 0.0001);
    }
    @Test
    @DisplayName("divide(): divide by zero throws exception")
    void divideByZero() {
        assertThrows(RuntimeException.class,
                () -> Calculator.divide(5.0, 0.0));
    }
}
