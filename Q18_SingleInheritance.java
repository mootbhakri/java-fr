import java.util.Scanner;
class Person {
    String name;
    int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Employee extends Person {
    double salary;
    public Employee(String name, int age, double salary) {
        super(name, age);
        this.salary = salary;
    }
    public void displayEmployee() {
        displayPerson();
        System.out.println("Salary: Rs." + salary);
    }
}
public class Q18_SingleInheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        Employee emp = new Employee(name, age, salary);
        System.out.println("\n--- Employee Details ---");
        emp.displayEmployee();
        sc.close();
    }
}
