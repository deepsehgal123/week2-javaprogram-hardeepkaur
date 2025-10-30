package javaprogramme;

import java.util.Scanner;

public class BinaryNumbers {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Step 1: Take two binary numbers as input
            System.out.print("Input first binary number: ");
            String binary1 = scanner.nextLine();

            System.out.print("Input second binary number: ");
            String binary2 = scanner.nextLine();

            // Step 2: Convert binary numbers to decimal
            int num1 = Integer.parseInt(binary1, 2);
            int num2 = Integer.parseInt(binary2, 2);

            // Step 3: Add the decimal numbers
            int sum = num1 + num2;

            // Step 4: Convert the sum back to binary
            String binarySum = Integer.toBinaryString(sum);

            // Step 5: Display the result
            System.out.println("Sum of two binary numbers: " + binarySum);

            scanner.close();
        }
    }

