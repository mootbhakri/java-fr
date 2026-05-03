import java.util.Scanner;
class Person {
    String name;
    int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Student extends Person {
    int rollNumber;
    public Student(String name, int age, int rollNumber) {
        super(name, age);
        this.rollNumber = rollNumber;
    }
    @Override
    public void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
    }
}
public class Q13_SuperKeyword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();
        Student s = new Student(name, age, roll);
        System.out.println("\n--- Student Details ---");
        s.display();
        sc.close();
    }
}
