package org.codedifferently;
import java.util.Scanner;
import java.util.Random;





public class Main {
    public static void main(String[] args) {

        //Makes new instance of scanner
        Scanner scr = new Scanner(System.in);
        Random random = new Random();



        System.out.println("Enter your name: ");
        String name = scr.nextLine();

        System.out.println("Enter your budget: ");
        double budget = scr.nextDouble();

        System.out.println("Enter a coupon code: ");
        String couponCode = scr.nextLine();




    }
}
