package com.studentResult;

import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                ====================
                   Student Result  \s
                =====================""");

        double programmingMarks;
        double databaseMarks;
        double networkingMarks;


        System.out.println("Enter Programming Mark: ");
        programmingMarks = scanner.nextDouble();
        System.out.println("Enter Database Mark: ");
        databaseMarks = scanner.nextDouble();
        System.out.println("Enter Networking Mark: ");
        networkingMarks = scanner.nextDouble();

        double studentTotalMark = programmingMarks + databaseMarks + networkingMarks;
        double studentAverageMark = studentTotalMark/3.0;

        boolean isProgrammingPass = programmingMarks >= 40;
        boolean isDatabasePass = databaseMarks >= 40;
        boolean isNetworkPass = networkingMarks >= 40;
        boolean passAllSubject = isProgrammingPass && isNetworkPass && isDatabasePass;

        System.out.println("""
                ====================
                   Student Result  \s
                =====================""");
        System.out.println("Programming: " + programmingMarks);
        System.out.println("Database: " + databaseMarks);
        System.out.println("Network: " + networkingMarks);

        System.out.println("Total Mark: " + studentTotalMark);
        System.out.printf("Average Mark %.2f%n" , studentAverageMark);

        System.out.println("Programming Pass: " + isProgrammingPass);
        System.out.println("Database Pass: " + isDatabasePass);
        System.out.println("Network Pass: " + isNetworkPass);
        System.out.println("Passed All: " + passAllSubject);

    }
}
