package com.RectangleCalculator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double width;
        double height;

        System.out.println("Enter width: ");
        width = scanner.nextDouble();

        System.out.println("Enter height: ");
        height = scanner.nextDouble();


        System.out.println("Area: " + width * height);
        System.out.println("Perimeter: " + 2 * (width + height));
    }
}
