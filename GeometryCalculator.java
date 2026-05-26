// GeometryCalculator.java
public class GeometryCalculator {
    public static void main(String[] args) {
        System.out.println("=== GEOMETRY CALCULATIONS ===\n");
        
        // Pythagorean Theorem
        double sideA = 3.0;
        double sideB = 4.0;
        double hypotenuse = Math.sqrt(Math.pow(sideA, 2) + Math.pow(sideB, 2));
        System.out.printf("1. Pythagorean Theorem\n");
        System.out.printf("   Side A: %.1f, Side B: %.1f\n", sideA, sideB);
        System.out.printf("   Hypotenuse: %.2f\n\n", hypotenuse);
        
        // Distance between two points
        double x1 = 2.0, y1 = 3.0;
        double x2 = 5.0, y2 = 7.0;
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        System.out.printf("2. Distance Formula\n");
        System.out.printf("   Point 1: (%.1f, %.1f)\n", x1, y1);
        System.out.printf("   Point 2: (%.1f, %.1f)\n", x2, y2);
        System.out.printf("   Distance: %.2f units\n\n", distance);
        
        // Slope of a line
        double slope = (y2 - y1) / (x2 - x1);
        System.out.printf("3. Slope of Line\n");
        System.out.printf("   Points (%.1f,%.1f) and (%.1f,%.1f)\n", x1, y1, x2, y2);
        System.out.printf("   Slope: %.2f\n\n", slope);
        
        // Perimeter of shapes
        System.out.printf("4. Perimeter Calculations\n");
        double rectLength = 10.0, rectWidth = 6.0;
        double rectPerimeter = 2 * (rectLength + rectWidth);
        System.out.printf("   Rectangle (L=%.1f, W=%.1f): Perimeter = %.2f\n", 
                         rectLength, rectWidth, rectPerimeter);
        
        double circleRadius = 5.0;
        double circumference = 2 * Math.PI * circleRadius;
        System.out.printf("   Circle (Radius=%.1f): Circumference = %.2f\n\n", 
                         circleRadius, circumference);
        
        // Quadratic Equation Solver
        double a = 1, b = -5, c = 6;
        double discriminant = b * b - 4 * a * c;
        System.out.printf("5. Quadratic Equation Solver\n");
        System.out.printf("   Equation: %.1fx² + %.1fx + %.1f = 0\n", a, b, c);
        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.printf("   Real and Different Roots: %.2f, %.2f\n", root1, root2);
        } else if (discriminant == 0) {
            double root = -b / (2 * a);
            System.out.printf("   Real and Equal Roots: %.2f\n", root);
        } else {
            double realPart = -b / (2 * a);
            double imaginaryPart = Math.sqrt(-discriminant) / (2 * a);
            System.out.printf("   Complex Roots: %.2f ± %.2fi\n", realPart, imaginaryPart);
        }
    }
}
