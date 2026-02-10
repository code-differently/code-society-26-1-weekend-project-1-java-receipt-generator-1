package org.codedifferently;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = scr.nextLine();

        System.out.println("Enter your budget: ");
        double budget = scr.nextDouble();
        scr.nextLine(); // consume leftover newline

        System.out.println("Enter a coupon code: ");
        String couponCode = scr.nextLine();

        // Create a Receipt object
        Receipt receipt = new Receipt();
        receipt.generateItemPrices(); // generates 3 separate items
        receipt.calculateSubtotal();
        receipt.applyCoupon(couponCode);
        receipt.calculateTax();
        receipt.calculateFinalTotal();

        // Create a Visit object
        Visit visit = new Visit(name);
        visit.generateReceiptCode();
        boolean withinBudget = visit.checkBudget(receipt.finalTotal, budget);

        // Print the receipt
        System.out.println("\n--- Receipt ---");
        visit.printReceiptCode();
        receipt.printReceiptDetails();
        System.out.println("Within budget: " + withinBudget);
    }
}
