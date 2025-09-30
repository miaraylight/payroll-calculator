package com.pluralsight;

import java.sql.SQLOutput;
import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = scanner.nextLine();

        System.out.println("Hours worked:");
        double hours = scanner.nextDouble();

        System.out.println("Pay rate:");
        double rate = scanner.nextDouble();
    }
}
