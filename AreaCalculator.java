// AreaCalculator.java
public class AreaCalculator {
    public static void main(String[] args) {
        System.out.println("=== AREA CALCULATIONS ===\n");
        
        // Circle area
        double radius = 7.5;
        double circleArea = Math.PI * radius * radius;
        System.out.printf("1. Circle (Radius = %.1f): Area = %.2f sq units\n", 
                         radius, circleArea);
        
        // Rectangle area
        double length = 12.5;
        double width = 8.5;
        double rectangleArea = length * width;
        System.out.printf("2. Rectangle (Length = %.1f, Width = %.1f): Area = %.2f sq units\n", 
                         length, width, rectangleArea);
        
        // Triangle area
        double base = 10.0;
        double height = 6.0;
        double triangleArea = 0.5 * base * height;
        System.out.printf("3. Triangle (Base = %.1f, Height = %.1f): Area = %.2f sq units\n", 
                         base, height, triangleArea);
        
        // Square area
        double side = 9.0;
        double squareArea = side * side;
        System.out.printf("4. Square (Side = %.1f): Area = %.2f sq units\n", 
                         side, squareArea);
        
        // Trapezoid area
        double base1 = 8.0, base2 = 12.0, trapHeight = 5.0;
        double trapezoidArea = 0.5 * (base1 + base2) * trapHeight;
        System.out.printf("5. Trapezoid (Base1 = %.1f, Base2 = %.1f, Height = %.1f): Area = %.2f sq units\n", 
                         base1, base2, trapHeight, trapezoidArea);
    }
}
