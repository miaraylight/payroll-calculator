package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter your full name: ");
        String employeeName = scanner.nextLine();

        System.out.println("Enter the number of hours you worked this week: ");
        double hoursWorked = scanner.nextDouble();

        System.out.println("Enter your hourly pay rate: ");
        double hourlyRate = scanner.nextDouble();

        double grossPay;

        if (hoursWorked > 40) {
            double regularHours = 40;
            double overtimeHours = hoursWorked - regularHours;

            double regularPay = regularHours * hourlyRate;
            double overtimePay = overtimeHours * (hourlyRate * 1.5);

            grossPay = regularPay + overtimePay;

            System.out.printf("%nPayroll Summary for %s:%n", employeeName);
            System.out.printf("Regular pay (%.2f hrs @ $%.2f/hr): $%.2f%n", regularHours, hourlyRate, regularPay);
            System.out.printf("Overtime pay (%.2f hrs @ $%.2f/hr): $%.2f%n", overtimeHours, hourlyRate * 1.5, overtimePay);
        } else {
            grossPay = hoursWorked * hourlyRate;

            System.out.printf("%nPayroll Summary for %s:%n", employeeName);
            System.out.printf("Regular pay (%.2f hrs @ $%.2f/hr): $%.2f%n", hoursWorked, hourlyRate, grossPay);
        }

        System.out.printf("Total gross pay: $%.2f%n", grossPay);
    }

}
