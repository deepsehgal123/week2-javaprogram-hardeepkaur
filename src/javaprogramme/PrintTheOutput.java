package javaprogramme;

public class PrintTheOutput {

    public static void main(String[] args) {
        // Step 1: Define the numbers in the expression
        double num1 = 25.5;
        double num2 = 3.5;
        double num3 = 40.5;
        double num4 = 4.5;

        // Step 2: Compute the numerator and denominator
        double numerator = (num1 * num2) - (num2 * num2);
        double denominator = num3 - num4;

        // Step 3: Compute the final result
        double result = numerator / denominator;

        // Step 4: Display the result
        System.out.println(result);
    }
}