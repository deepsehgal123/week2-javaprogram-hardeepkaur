package javaprogramme;

public class PerimeterOfRectangle {
    public static void main(String[] args) {
            // Step 1: Define width and height
            double width = 5.6;
            double height = 8.5;

            // Step 2: Calculate area
            double area = width * height;

            // Step 3: Calculate perimeter
            double perimeter = 2 * (width + height);

            // Step 4: Display results
            System.out.println("Area is " + width + " * " + height + " = " + area);
            System.out.println("Perimeter is 2 * (" + width + " + " + height + ") = " + perimeter);
        }
    }

