package com.mycompany.app;


public class Calculator {
    public int add(int a, int b) {
        // TODO: retourner la somme
        return a + b;
    }

    public int divide(int a, int b) {
        // TODO: retourner la division (attention à la division par zéro)
       if (b == 0) {
          throw new ArithmeticException("Division by zero");
       } else {
           return a / b;
       }
    }

    public int multiply(int a, int b) {
        // TODO: retourner le produit
        return a * b;
    }

    public int subtract(int a, int b) {
        // TODO: retourner la soustraction
        return a - b;
    }

    public int power(int a, int b) {
        if (b < 0) {
            throw new IllegalArgumentException("Negative exponent not supported");
        }
        return (int) Math.pow(a, b);
    }
}