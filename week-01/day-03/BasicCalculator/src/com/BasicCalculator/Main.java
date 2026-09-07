package com.BasicCalculator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double firstNumber;
        double secondNumber;

        System.out.println("Enter a number: ");
        firstNumber = scanner.nextDouble();

        System.out.println("Enter a Second number (0 invalid value): ");
        secondNumber = scanner.nextDouble();

        System.out.println("Addition: " + firstNumber + secondNumber);

        System.out.println("Subtraction: " + (firstNumber - secondNumber));
        System.out.println("Multiplication: " + firstNumber * secondNumber);
        System.out.printf("Division: %.2f" , (firstNumber / secondNumber));
        System.out.println("\nRemainder :" + firstNumber % secondNumber);

    }
}
