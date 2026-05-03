import java.util.Scanner;
class PercentageCalculator implements Runnable {
    private double[] marks;
    public PercentageCalculator(double[] marks) {
        this.marks = marks;
    }
    @Override
    public void run() {
        double total = 0;
        for (double m : marks) total += m;
        double percentage = total / marks.length;
        System.out.println("\n[Thread] Percentage calculated: " + percentage + "%");
        if (percentage >= 60) System.out.println("[Thread] Result: Pass");
        else System.out.println("[Thread] Result: Fail");
    }
}
public class Q22_StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] marks = new double[5];
        System.out.println("Enter marks for 5 subjects:");
        try {
            for (int i = 0; i < 5; i++) {
                System.out.print("Subject " + (i + 1) + ": ");
                marks[i] = sc.nextDouble();
                if (marks[i] < 0 || marks[i] > 100) {
                    throw new ArithmeticException("Marks must be between 0 and 100.");
                }
            }
            Thread t = new Thread(new PercentageCalculator(marks));
            t.start();
        } catch (ArithmeticException e) {
            System.out.println("Invalid marks: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            System.out.println("Marks input process finished.");
        }
        sc.close();
    }
}
