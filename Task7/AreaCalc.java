//package Task7;

// public class AreaCalc {
//     public static void main(String args[]) {
//         double pi, r, a;
//         r = 10.8; 
//         pi = 3.1416;
//         a = pi * r * r; 
//         System.out.println("Area of circle is " + a);
//         }
// }

import java.util.Scanner; 

public class AreaCalc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 

        System.out.print("Enter the length of the rectangle: ");
        double length = scanner.nextDouble();

        System.out.print("Enter the width of the rectangle: ");
        double width = scanner.nextDouble();

        double area = length * width;

        System.out.println("The area of the rectangle is: " + area);
        
        scanner.close();  
    }
}

