package com.ProductInformation;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter product name: ");
        String productName = scanner.nextLine();

        System.out.println("Enter quantity: ");
        int quantity = scanner.nextInt();

        System.out.println("Enter Price: ");
        double price = scanner.nextDouble();

        System.out.println("Product Information");
        System.out.println("-------------------");

        System.out.println("Product Name: " + productName);
        System.out.println("Product Quantity: " + quantity);
        System.out.println("Product Price : " + price);
    }
}
