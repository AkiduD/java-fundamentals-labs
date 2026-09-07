package com.OperatorPlayground;

public class Main {
    public static void main(String[] args) {
        int numberA = 20;
        int numberB = 6;

        System.out.println(numberA + numberB);
        System.out.println(numberA - numberB);
        System.out.println(numberA * numberB);
        System.out.println(numberA / numberB);
        System.out.println(numberA % numberB);

        System.out.println(numberA > numberB);
        System.out.println(numberA < numberB);
        System.out.println(numberA == numberB);
        System.out.println(numberA != numberB );

        System.out.println("\n");
        System.out.println((numberA > numberB) && (numberA == numberB));
        System.out.println((numberA > numberB) && !(numberA == numberB));
        System.out.println((numberA > numberB) || (numberA == numberB));


    }
}
