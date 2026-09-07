package com.LaptopInfo;

public class Main {
    public static void main(String[] args) {
        String brand = "Asus";
        byte RAM_amount = 16;
        byte storage = 1;
        double price = 200_000.00;
        boolean has_SSD = true;
        String CPU_model = "Intel";
        byte rating = 5;

        System.out.println("Brand: " + brand);
        System.out.println("RAM amount(GB): " + RAM_amount);
        System.out.println("Storage(GB): " + storage);
        System.out.println("Price(RS): " + price);
        System.out.println("Is Have a SSD: " + has_SSD);
        System.out.println("CPU model: " + CPU_model);
        System.out.println("Rating: " + rating);

    }
}