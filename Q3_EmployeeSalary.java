import java.util.Scanner;
class Employee {
    protected int employeeID;
    protected String name;
    private double salary;
    public Employee(int employeeID, String name, double salary) {
        this.employeeID = employeeID;
        this.name = name;
        this.salary = salary;
    }
    public void updateSalary(double newSalary) {
        if (newSalary > 0) {
            salary = newSalary;
            System.out.println("Salary updated successfully.");
        } else {
            System.out.println("Invalid salary.");
        }
    }
    public void displaySalary() {
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
    public double calculateBonus() {
        return salary * 0.10;
    }
    protected double getSalary() {
        return salary;
    }
}
class Manager extends Employee {
    public Manager(int employeeID, String name, double salary) {
        super(employeeID, name, salary);
    }
    @Override
    public double calculateBonus() {
        return getSalary() * 0.20;
    }
    @Override
    public void displaySalary() {
        super.displaySalary();
        System.out.println("Role: Manager");
    }
}
public class Q3_EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter employee name: ");
        String name = sc.nextLine();
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        Employee emp = new Employee(id, name, salary);
        System.out.println("\n--- Employee Details ---");
        emp.displaySalary();
        System.out.println("Bonus: " + emp.calculateBonus());
        System.out.print("\nEnter manager ID: ");
        int mid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter manager name: ");
        String mname = sc.nextLine();
        System.out.print("Enter manager salary: ");
        double msalary = sc.nextDouble();
        Manager mgr = new Manager(mid, mname, msalary);
        System.out.println("\n--- Manager Details ---");
        mgr.displaySalary();
        System.out.println("Bonus: " + mgr.calculateBonus());
        sc.close();
    }
}
