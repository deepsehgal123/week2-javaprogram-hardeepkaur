package javaprogramme;

import java.util.Scanner;

public class RemainderNumbers {

        public static void main(String[] args) {
            // Step 1: Create a Scanner object to take user input
            Scanner scanner = new Scanner(System.in);

            // Step 2: Ask the user to enter a decimal number
            System.out.print("Input a Decimal Number: ");
            int decimal = scanner.nextInt();

            // Step 3: Convert the decimal number to binary
            String binary = Integer.toBinaryString(decimal);

            // Step 4: Display the result
            System.out.println("Binary number is: " + binary);

            // Step 5: Close the scanner
            scanner.close();
        }
    }

