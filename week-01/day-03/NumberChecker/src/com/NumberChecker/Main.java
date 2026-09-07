package com.NumberChecker;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Enter a integer Number: ");
        int num = scanner.nextInt();

        int reminder = num %= 2;

        boolean isEven = reminder == 0;
        boolean isOdd = reminder != 0;
        System.out.println("Is Even: " + isEven);
        System.out.println("Is Odd: "+ isOdd);

    }
}
