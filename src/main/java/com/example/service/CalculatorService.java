package com.example.service;

public class CalculatorService {
    public int calculate(int a, int b) {
        return a + b;
    }

    public Integer divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль!");
        }
        return a / b;
    }
}
