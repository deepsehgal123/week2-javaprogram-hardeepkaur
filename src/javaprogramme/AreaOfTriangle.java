package javaprogramme;

import java.util.Scanner;

public class AreaOfTriangle {

    public static void main(String[] args) {
        // Step 1: Create a Scanner object to take input from the user
        Scanner scanner = new Scanner(System.in);

        // Step 2: Ask the user to enter the base of the triangle
        System.out.print("Enter the base of the triangle: ");
        double base = scanner.nextDouble();

        // Step 3: Ask the user to enter the height of the triangle
        System.out.print("Enter the height of the triangle: ");
        double height = scanner.nextDouble();

        // Step 4: Calculate the area
        double area = 0.5 * base * height;

        // Step 5: Display the result
        System.out.println("The area of the triangle with base " + base + " and height " + height + " is: " + area);

        // Step 6: Close the scanner
        scanner.close();
    }
}