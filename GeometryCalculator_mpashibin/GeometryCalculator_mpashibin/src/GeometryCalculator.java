// Name: Mady Pashibin
// Date: 02/26/2024
// Test the Geometry Class to make calculations

import java.util.Scanner;

public class GeometryCalculator {
    public static void main(String[] args) {
        int choice;

        // Create a do-while loop to contain the menu
        do {
            choice = getMenuChoice();

            switch (choice) {
                case 1:
                    circle();
                    break;
                case 2:
                    rectangle();
                    break;
                case 3:
                    triangle();
                    break;
                case 4: // End do-while loop
                    System.out.println("Goodbye!");
                    break;
                default: // Validate the user's input
                    System.out.println("\nError. Please enter 1, 2, 3, or 4.");
            }

        } while (choice != 4);
    }

    public static int getMenuChoice() {
        // Display the menu to the user

        int menuChoice;
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Geometry Calculator\n");
        System.out.println("1. Calculate the Area of a Circle\n");
        System.out.println("2. Calculate the Area of a Rectangle\n");
        System.out.println("3. Calculate the Area of a Triangle\n");
        System.out.println("4. Quit\n\n");
        System.out.print("Enter your choice (1-4):");

        menuChoice = keyboard.nextInt();

        while (menuChoice < 1 || menuChoice > 4) {
            // Validate the user's input
            System.out.print("\nError: Enter 1, 2, 3, or 4:");
            menuChoice = keyboard.nextInt();
        }

        return menuChoice;
    }

    public static void circle() {
        // Declare variables
        double radius;
        Scanner keyboard = new Scanner(System.in);

        // Prompt for radius
        System.out.print("Please enter the radius of the circle: ");
        radius = keyboard.nextDouble();

        // Validate the user's input to make sure it is a positive number
        while (radius <= 0) {
            System.out.print("Error: Please enter a positive value > 0: \n");
            radius = keyboard.nextDouble();
        }

        // Call the circle calculation method from the Geometry Class
        double area = Geometry.circleArea(radius);
        System.out.println("For a circle with a radius of " + radius + ", the circle's area is " + area + "\n");
    }

    public static void rectangle() {
        //Declare variables
        double length;
        double width;
        Scanner keyboard = new Scanner(System.in);

        // Prompt for rectangle length
        System.out.print("Please enter the length of the rectangle: ");
        length = keyboard.nextDouble();

        // Validate input to make sure length is a positive number
        while (length <= 0) {
            System.out.print("Error: Please enter a positive value > 0: \n");
            length = keyboard.nextDouble();
        }

        // Prompt for rectangle width
        System.out.print("Please enter the width of the rectangle: ");
        width = keyboard.nextDouble();

        // Validate input to make sure width is a positive number
        while (width <= 0) {
            System.out.print("Error: Please enter a positive value > 0: \n");
            width = keyboard.nextDouble();
        }

        // Call the rectangle calculation method from the Geometry Class
        double area = Geometry.rectangleArea(length, width);
        System.out.println("For a rectangle with a length of " + length + " and a width of " + width + ", the rectangle's area is " + area + "\n");
    }

    public static void triangle() {
        // Declare variables
        double base;
        double height;
        Scanner keyboard = new Scanner(System.in);

        // Prompt for length of triangle's base
        System.out.print("Please enter the length of the triangle's base: ");
        base = keyboard.nextDouble();

        // Validate input to make sure it is a positive number
        while (base <= 0) {
            System.out.print("Error: Please enter a positive value > 0: \n");
            base = keyboard.nextDouble();
        }

        // Prompt for the height of the triangle
        System.out.print("Please enter the height of the triangle: ");
        height = keyboard.nextDouble();

        // Validate input to make sure it is a positive number
        while (height <= 0) {
            System.out.print("Error: Please enter a positive value > 0: \n");
            height = keyboard.nextDouble();
        }

        // Call the triangle calculation method in the Geometry Class
        double area = Geometry.triangleArea(base, height);
        System.out.println("For a triangle with a base of " + base + " and a height of " + height + ", the triangle's area is " + area + "\n");
    }
}
