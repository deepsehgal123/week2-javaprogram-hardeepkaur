package javaprogramme;

import java.util.Scanner;

public class Table {

        public static void main(String[] args) {
            // Step 1: Create a Scanner object to read input from the user
            Scanner scanner = new Scanner(System.in);

            // Step 2: Ask the user to enter a number
            System.out.print(" Input a number:");
            int number = scanner.nextInt();

            // Step 3: Print the multiplication table up to 10
            System.out.println("Multiplication table of " + number + ":");
            for (int i = 1; i <= 10; i++) {
                int result = number * i;
                System.out.println(number + " x " + i + " = " + result);
            }

            // Step 4: Close the scanner
            scanner.close();
        }
    }

