import java.util.Scanner;
abstract class Shape {
    public abstract double calculateArea();
    public void displayShapeType() {
        System.out.println("This is a Shape.");
    }
}
class Circle extends Shape {
    private double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
    @Override
    public void displayShapeType() {
        System.out.println("This is a Circle.");
    }
}
class Rectangle extends Shape {
    private double length, width;
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    @Override
    public double calculateArea() {
        return length * width;
    }
    @Override
    public void displayShapeType() {
        System.out.println("This is a Rectangle.");
    }
}
public class Q14_AbstractClasses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter circle radius: ");
        double r = sc.nextDouble();
        System.out.print("Enter rectangle length: ");
        double l = sc.nextDouble();
        System.out.print("Enter rectangle width: ");
        double w = sc.nextDouble();
        Shape c = new Circle(r);
        Shape rect = new Rectangle(l, w);
        System.out.println("\n--- Shapes ---");
        c.displayShapeType();
        System.out.println("Area: " + c.calculateArea());
        rect.displayShapeType();
        System.out.println("Area: " + rect.calculateArea());
        sc.close();
    }
}
