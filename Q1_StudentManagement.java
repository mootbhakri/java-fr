import java.util.Scanner;
class Student {
    private String name;
    private int rollNumber;
    private double marks;
    public Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }
    public void setMarks(double marks) {
        this.marks = marks;
    }
    public double getMarks() {
        return marks;
    }
    public String calculateGrade() {
        if (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B";
        else if (marks >= 60) return "C";
        else return "F";
    }
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
    }
}
class GraduateStudent extends Student {
    public GraduateStudent(String name, int rollNumber) {
        super(name, rollNumber);
    }
    @Override
    public String calculateGrade() {
        if (getMarks() >= 85) return "Distinction";
        else if (getMarks() >= 70) return "First Class";
        else if (getMarks() >= 55) return "Second Class";
        else if (getMarks() >= 40) return "Pass";
        else return "Fail";
    }
}
public class Q1_StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();
        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();
        Student s = new Student(name, roll);
        s.setMarks(marks);
        System.out.println("\n--- Student Details ---");
        s.display();
        System.out.print("\nEnter graduate student name: ");
        sc.nextLine();
        String gname = sc.nextLine();
        System.out.print("Enter roll number: ");
        int groll = sc.nextInt();
        System.out.print("Enter marks: ");
        double gmarks = sc.nextDouble();
        GraduateStudent gs = new GraduateStudent(gname, groll);
        gs.setMarks(gmarks);
        System.out.println("\n--- Graduate Student Details ---");
        gs.display();
        sc.close();
    }
}
