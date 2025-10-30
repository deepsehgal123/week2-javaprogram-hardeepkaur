package javaprogramme;

import java.util.Scanner;

public class DegreeCelsius {
    public static void main(String[] args) {
            // Step 1: Create a Scanner object to take input from the user
            Scanner scanner = new Scanner(System.in);

            // Step 2: Ask the user to enter temperature in Fahrenheit
            System.out.print("Enter temperature in Fahrenheit: ");
            double fahrenheit = scanner.nextDouble();

            // Step 3: Convert Fahrenheit to Celsius
            double celsius = (fahrenheit - 32) * 5 / 9;

            // Step 4: Display the result
            System.out.println(fahrenheit + "°F is equal to " + celsius + "°C");

            // Step 5: Close the scanner
            scanner.close();
        }
    }

