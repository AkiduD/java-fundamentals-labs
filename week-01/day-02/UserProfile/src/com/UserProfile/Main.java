package com.UserProfile;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter your country: ");
        String country = scanner.nextLine();

        System.out.println("Enter your language: ");
        String language = scanner.nextLine();


        System.out.println("Enter your height: ");
        double height = scanner.nextDouble();

        System.out.println("Are you a student: ");
        boolean isStudent = scanner.nextBoolean();

        System.out.println("========================");
        System.out.println("USER PROFILE");
        System.out.println("========================\n");

        System.out.println("Name: "+ name);
        System.out.println("Age: "+ age);
        System.out.println("Country: "+ country);
        System.out.println("Language: "+ language);
        System.out.println("Height: "+ height);
        System.out.println("Student: "+ isStudent);

        System.out.println("\n========================");


    }
}
