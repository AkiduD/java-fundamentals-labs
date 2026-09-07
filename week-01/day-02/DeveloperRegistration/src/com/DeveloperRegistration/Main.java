package com.DeveloperRegistration;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /*
        =====================================
       DEVELOPER REGISTRATION
=====================================

Name                 :
Age                  :
Country              :
Target Role          :
Primary Language     :
Experience           :
Expected Allowance   :
Currently Studying   :

=====================================
          REGISTRATION SAVED
=====================================
        */
       /* String name = "Akidu Dehan";
        int age = 24;
        String country = "Sri Lanka";
        String targetRole = "Software Enginner";
        String primaryLanguage = "Sinhala";
        int experience = 2;
        double  expectedAllowance= 170.12;
        boolean isStudent = true; */

        System.out.println("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter your country: ");
        String country = scanner.nextLine();

        System.out.println("Enter your target tole: ");
        String targetRole = scanner.nextLine();

        System.out.println("Enter your Primary Language: ");
        String primaryLanguage = scanner.nextLine();


        System.out.println("Enter your Experience(Years ex: 1): ");
        int experience = scanner.nextInt();

        System.out.println("Enter your expected allowance: ");
        double  expectedAllowance = scanner.nextDouble();


        System.out.println("Are you a Student(true/false): ");
        boolean isStudent = scanner.nextBoolean();

        System.out.println("\n========================");
        System.out.println(" DEVELOPER REGISTRATION ");
        System.out.println("========================\n");

        System.out.println("Name: "+ name);
        System.out.println("Age: "+ age);
        System.out.println("Country: "+ country);
        System.out.println("Target Role: "+ targetRole);
        System.out.println("Language: "+ primaryLanguage);
        System.out.println("Experience: "+ experience);
        System.out.println("Expected Allowance: "+ expectedAllowance);
        System.out.println("Currently Studying: "+ isStudent);

        System.out.println("\n========================");
        System.out.println("   REGISTRATION SAVED   ");
        System.out.println("========================");


    }
}

