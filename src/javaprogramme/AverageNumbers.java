package javaprogramme;

import java.util.Scanner;

public class AverageNumbers {

    public static void main(String[] args) {
            // Step 1: Create a Scanner object to read input from the user
            Scanner scanner = new Scanner(System.in);

            // Step 2: Ask the user to enter three numbers
            System.out.print("Enter the first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter the second number: ");
            double num2 = scanner.nextDouble();

            System.out.print("Enter the third number: ");
            double num3 = scanner.nextDouble();

            // Step 3: Calculate the average
            double average = (num1 + num2 + num3) / 3;

            // Step 4: Display the result
            System.out.println("The average of the three numbers is: " + average);

            // Step 5: Close the scanner
            scanner.close();
        }
    }

