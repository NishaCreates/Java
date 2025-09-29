// Abstract class Shape
abstract class Shape {

    public abstract double calculateArea();

    public void displayShapeName() {
        System.out.println("This is a shape.");
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

   
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }
}

public class Example3 {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        System.out.println("Circle Area: " + circle.calculateArea());
        circle.displayShapeName();

        Shape rectangle = new Rectangle(4, 3);
        System.out.println("Rectangle Area: " + rectangle.calculateArea());
        rectangle.displayShapeName();
    }
}

