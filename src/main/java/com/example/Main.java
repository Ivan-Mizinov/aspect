package com.example;

import com.example.model.Employee;
import com.example.service.CalculatorService;

public class Main {
    public static void main(String[] args) {

        CalculatorService calculator = new CalculatorService();
        calculator.calculate(10, 20);

        Employee employee = new Employee("John", "Smith");
        employee.getName();

        try {
            calculator.divide(10, 0);
        } catch (ArithmeticException e) {}

    }
}