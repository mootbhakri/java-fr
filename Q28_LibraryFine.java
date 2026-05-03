import java.util.Scanner;
class FineCalculator extends Thread {
    private int lateDays;
    private double finePerDay = 2.0;
    public FineCalculator(int lateDays) {
        this.lateDays = lateDays;
    }
    @Override
    public void run() {
        double totalFine = lateDays * finePerDay;
        System.out.println("\n[Thread] Fine Calculation:");
        System.out.println("Late Days: " + lateDays);
        System.out.println("Fine per Day: Rs." + finePerDay);
        System.out.println("Total Fine: Rs." + totalFine);
        System.out.println("[Thread] Receipt generated.");
    }
}
public class Q28_LibraryFine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of late days: ");
        int days = sc.nextInt();
        try {
            if (days < 0) {
                throw new IllegalArgumentException("Late days cannot be negative.");
            }
            System.out.println("Late days accepted: " + days);
            new FineCalculator(days).start();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Library fine system process ended.");
        }
        sc.close();
    }
}
