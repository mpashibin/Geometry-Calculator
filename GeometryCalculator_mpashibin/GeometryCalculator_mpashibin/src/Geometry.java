// Name: Mady Pashibin
// Date: 02/26/2024
// Create a program to calculate the area of different geometric shapes
public class Geometry {
    // Create our static methods
    public static double circleArea(double radius) {
        return Math.PI * radius * radius;
    }

    public static double rectangleArea(double length, double width) {
        return length * width;
    }

    public static double triangleArea(double base, double height) {
        return base * height * 0.5;
    }
}
