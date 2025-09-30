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

        if (hours > 40) {
            double overtime = hours - 40;
            double overtimePay = overtime * (rate * 1.5);
            double standartHours = 40 * rate;

            System.out.printf("Your gross pay is: %f + %f", standartHours, overtimePay);
        }
    }
}
