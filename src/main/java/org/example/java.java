package org.example;


import java.util.Scanner;

public class java {
        public static void main(String[] args) {
            // Create a Scanner object to read user input
            Scanner scanner = new Scanner(System.in);

            // Prompt user for the first number
            System.out.print("Enter the first number: ");
            double num1 = scanner.nextDouble();

            // Prompt user for the second number
            System.out.print("Enter the second number: ");
            double num2 = scanner.nextDouble();

            // Perform basic arithmetic operations
            double sum = num1 + num2;          // Addition
            double difference = num1 - num2;   // Subtraction
            double product = num1 * num2;      // Multiplication
            double quotient = num1 / num2;     // Division
            double remainder = num1 % num2;    // Modulus (Remainder)

            // Display the results
            System.out.println("\n--- Results ---");
            System.out.println(num1 + " + " + num2 + " = " + sum);
            System.out.println(num1 + " - " + num2 + " = " + difference);
            System.out.println(num1 + " * " + num2 + " = " + product);
            System.out.println(num1 + " / " + num2 + " = " + quotient);
            System.out.println(num1 + " % " + num2 + " = " + remainder);

            // Close the scanner resource
            scanner.close();
        }
    }

