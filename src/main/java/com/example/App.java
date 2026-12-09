package com.example;

public class App {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        System.out.println("Welcome to GitHub Actions");
        System.out.println("Addition: " + add(10, 20));
        System.out.println("Multiplication: " + multiply(10, 20));
        System.out.println("Application Executed Successfully");
    }
}