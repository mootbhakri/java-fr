import java.util.Scanner;
class Shape {
    public double calculateArea() {
        return 0;
    }
    public void display() {
        System.out.println("Area: " + calculateArea());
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
    public void display() {
        System.out.println("Circle Area: " + calculateArea());
    }
}
class Rectangle extends Shape {
    private double length;
    private double width;
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    @Override
    public double calculateArea() {
        return length * width;
    }
    @Override
    public void display() {
        System.out.println("Rectangle Area: " + calculateArea());
    }
}
class Triangle extends Shape {
    private double base;
    private double height;
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
    @Override
    public void display() {
        System.out.println("Triangle Area: " + calculateArea());
    }
}
public class Q5_ShapeArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter circle radius: ");
        double r = sc.nextDouble();
        System.out.print("Enter rectangle length and width: ");
        double l = sc.nextDouble(), w = sc.nextDouble();
        System.out.print("Enter triangle base and height: ");
        double b = sc.nextDouble(), h = sc.nextDouble();
        Shape[] shapes = {new Circle(r), new Rectangle(l, w), new Triangle(b, h)};
        System.out.println("\n--- Area Calculations ---");
        for (Shape s : shapes) {
            s.display();
        }
        sc.close();
    }
}
