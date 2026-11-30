package edu.se;

public class Calculator {
    public static double add(double a, double b) {
        return a + b;
    }
    public static double multiply(double a, double b) {
        return a * b;
    }
    public static double sqrt(double x) {
        return Math.sqrt(x);
    }
    public static int add(int a, int b) {
        return a + b;
    }
    public static int multiply(int a, int b) {
        return a * b;
    }
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new RuntimeException("Cannot divide by zero");
        }
        return a / b;
    }
}