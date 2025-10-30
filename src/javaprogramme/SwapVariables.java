package javaprogramme;

import java.util.Scanner;

public class SwapVariables {
    public static void main(String[] args) {
            // Step 1: Create a Scanner object to read input
            Scanner scanner = new Scanner(System.in);

            // Step 2: Ask the user to enter two numbers
            System.out.print("Enter the first number: ");
            int a = scanner.nextInt();

            System.out.print("Enter the second number: ");
            int b = scanner.nextInt();

            // Step 3: Display values before swapping
            System.out.println("Before swapping: a = " + a + ", b = " + b);

            // Step 4: Swap the values using a temporary variable
            int temp = a;
            a = b;
            b = temp;

            // Step 5: Display values after swapping
            System.out.println("After swapping: a = " + a + ", b = " + b);

            // Step 6: Close the scanner
            scanner.close();
        }
    }


