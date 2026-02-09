package org.codedifferently;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        //Makes new instance of scanner
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Enter your budget: ");
        double budget = scanner.nextDouble();

        System.out.println("Enter a coupon code: ");
        String couponCode = scanner.next();



    }
}
