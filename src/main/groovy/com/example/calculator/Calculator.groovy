package com.example.calculator

class Calculator {
    private int result = 0

    int add(int a, int b) {
        result = a + b
        return result
    }

    int subtract(int a, int b) {
        result = a - b
        return result
    }

    int multiply(int a, int b) {
        result = a * b
        return result
    }

    int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero")
        }
        result = a / b
        return result
    }

    int getResult() {
        return result
    }

    void reset() {
        result = 0
    }
}