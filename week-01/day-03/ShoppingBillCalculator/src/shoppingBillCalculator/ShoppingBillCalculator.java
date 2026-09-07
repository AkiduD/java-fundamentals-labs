package shoppingBillCalculator;

import java.util.Scanner;

public class ShoppingBillCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter product name: ");
        String productName = scanner.nextLine();

        System.out.println("Enter item price: ");
        double pricePerItem = scanner.nextDouble();

        System.out.println("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter discount percentage: ");
        int discountPercentage = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter tax percentage: ");
        int taxPercentage = scanner.nextInt();

        double subTotal = pricePerItem * quantity;
        double discountAmount = subTotal * ((double) discountPercentage /100);
        double priceAfterDiscount = subTotal - discountAmount;
        double taxAmount = priceAfterDiscount * ((double) taxPercentage / 100);
        double finalAmount = priceAfterDiscount + taxAmount;

        boolean isExpensive = finalAmount > 100000;
        boolean isLargeOrder = quantity > 5;

        boolean isImportantOrder = isExpensive || isLargeOrder;



        System.out.println("===============\n" +
                           "  SHOPPING BILL  " +
                           "\n=================");
        System.out.println("Product Name: " + productName);
        System.out.println("Price per Item: " + pricePerItem);
        System.out.println("Quantity: " + quantity);

        System.out.println("\nSubtotal: " + subTotal);
        System.out.println("Discount: " + discountAmount);
        System.out.println("After Discount: " + priceAfterDiscount);
        System.out.println("Tax: " + taxAmount);
        System.out.println("Final amount: " + finalAmount);

        System.out.println("\nExpensive: " + isExpensive);
        System.out.println("Large order: " + isLargeOrder);
        System.out.println("Important order: " + isImportantOrder);

    }
}
