// VolumeCalculator.java
public class VolumeCalculator {
    public static void main(String[] args) {
        System.out.println("=== VOLUME CALCULATIONS ===\n");
        
        // Cube volume
        double side = 5.0;
        double cubeVolume = Math.pow(side, 3);
        System.out.printf("1. Cube (Side = %.1f): Volume = %.2f cubic units\n", 
                         side, cubeVolume);
        
        // Sphere volume
        double radius = 4.5;
        double sphereVolume = (4.0/3.0) * Math.PI * Math.pow(radius, 3);
        System.out.printf("2. Sphere (Radius = %.1f): Volume = %.2f cubic units\n", 
                         radius, sphereVolume);
        
        // Cylinder volume
        double cylRadius = 3.0;
        double cylHeight = 10.0;
        double cylinderVolume = Math.PI * Math.pow(cylRadius, 2) * cylHeight;
        System.out.printf("3. Cylinder (Radius = %.1f, Height = %.1f): Volume = %.2f cubic units\n", 
                         cylRadius, cylHeight, cylinderVolume);
        
        // Cone volume
        double coneRadius = 3.0;
        double coneHeight = 9.0;
        double coneVolume = (1.0/3.0) * Math.PI * Math.pow(coneRadius, 2) * coneHeight;
        System.out.printf("4. Cone (Radius = %.1f, Height = %.1f): Volume = %.2f cubic units\n", 
                         coneRadius, coneHeight, coneVolume);
        
        // Rectangular Prism volume
        double length = 8.0, width = 4.0, height = 6.0;
        double prismVolume = length * width * height;
        System.out.printf("5. Rectangular Prism (L = %.1f, W = %.1f, H = %.1f): Volume = %.2f cubic units\n", 
                         length, width, height, prismVolume);
    }
}
