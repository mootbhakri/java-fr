import java.util.Scanner;
class Shape {
    public void draw() {
        System.out.println("Drawing a generic shape.");
    }
}
class Circle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Circle.");
    }
}
class Square extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Square.");
    }
}
public class Q20_MethodOverriding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter shape to draw (circle/square/other): ");
        String type = sc.nextLine().toLowerCase();
        Shape s;
        if (type.equals("circle")) {
            s = new Circle();
        } else if (type.equals("square")) {
            s = new Square();
        } else {
            s = new Shape();
        }
        System.out.println("\n--- Drawing Demo ---");
        s.draw();
        System.out.println("\n--- All Shapes ---");
        Shape c = new Circle();
        Shape sq = new Square();
        c.draw();
        sq.draw();
        sc.close();
    }
}
