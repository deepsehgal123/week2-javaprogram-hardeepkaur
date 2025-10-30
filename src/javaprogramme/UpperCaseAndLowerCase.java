package javaprogramme;

import java.util.Scanner;

public class UpperCaseAndLowerCase {

        public static void main(String[] args) {
            // Step 1: Create a Scanner object to take input from the user
            Scanner scanner = new Scanner(System.in);

            // Step 2: Ask the user to enter a string in uppercase
            System.out.print("Enter a string in uppercase: ");
            String upperCaseString = scanner.nextLine();

            // Step 3: Convert the string to lowercase
            String lowerCaseString = upperCaseString.toLowerCase();

            // Step 4: Display the result
            System.out.println("The lowercase version is: " + lowerCaseString);

            // Step 5: Close the scanner
            scanner.close();
        }
    }


