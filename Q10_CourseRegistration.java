import java.util.Scanner;
class Course {
    protected String courseName;
    protected String code;
    private double fees;
    protected int studentsRegistered;
    public Course(String courseName, String code, double fees) {
        this.courseName = courseName;
        this.code = code;
        this.fees = fees;
        this.studentsRegistered = 0;
    }
    protected double getFees() {
        return fees;
    }
    public void registerStudent(String studentName) {
        studentsRegistered++;
        System.out.println(studentName + " registered for " + courseName);
    }
    public double calculateFees() {
        return fees;
    }
    public void display() {
        System.out.println("Course: " + courseName);
        System.out.println("Code: " + code);
        System.out.println("Fees: Rs." + calculateFees());
        System.out.println("Students Registered: " + studentsRegistered);
    }
}
class OnlineCourse extends Course {
    private double discountPercent;
    public OnlineCourse(String courseName, String code, double fees, double discountPercent) {
        super(courseName, code, fees);
        this.discountPercent = discountPercent;
    }
    @Override
    public double calculateFees() {
        return getFees() - (getFees() * discountPercent / 100);
    }
    @Override
    public void display() {
        System.out.println("Course: " + courseName + " (Online)");
        System.out.println("Code: " + code);
        System.out.println("Original Fees: Rs." + getFees());
        System.out.println("Discount: " + discountPercent + "%");
        System.out.println("Discounted Fees: Rs." + calculateFees());
        System.out.println("Students Registered: " + studentsRegistered);
    }
}
public class Q10_CourseRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter course name: ");
        String cname = sc.nextLine();
        System.out.print("Enter course code: ");
        String code = sc.nextLine();
        System.out.print("Enter fees: ");
        double fees = sc.nextDouble();
        System.out.print("Enter discount % for online course: ");
        double disc = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter student name to register: ");
        String student = sc.nextLine();
        OnlineCourse oc = new OnlineCourse(cname, code, fees, disc);
        oc.registerStudent(student);
        System.out.println("\n--- Course Details ---");
        oc.display();
        sc.close();
    }
}
