import java.util.Scanner;
class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String message) {
        super(message);
    }
}
class SalarySlipGenerator extends Thread {
    private String empName;
    private double salary;
    public SalarySlipGenerator(String empName, double salary) {
        this.empName = empName;
        this.salary = salary;
    }
    @Override
    public void run() {
        System.out.println("\n[Thread] Generating Salary Slip...");
        System.out.println("--- Salary Slip ---");
        System.out.println("Employee: " + empName);
        System.out.println("Gross Salary: Rs." + salary);
        System.out.println("Tax (10%): Rs." + (salary * 0.10));
        System.out.println("Net Salary: Rs." + (salary * 0.90));
    }
}
public class Q27_EmployeeSalaryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee name: ");
        String name = sc.nextLine();
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        try {
            if (salary < 0) {
                throw new InvalidSalaryException("Salary cannot be negative.");
            }
            if (salary == 0) {
                throw new ArithmeticException("Salary cannot be zero.");
            }
            System.out.println("Salary details accepted.");
            new SalarySlipGenerator(name, salary).start();
        } catch (InvalidSalaryException e) {
            System.out.println("Salary Error: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Input Error: " + e.getMessage());
        } finally {
            System.out.println("Salary management process ended.");
        }
        sc.close();
    }
}
