import java.util.Scanner;
class UnderAgeException extends Exception {
    public UnderAgeException(String message) {
        super(message);
    }
}
class VoterVerification extends Thread {
    private String name;
    public VoterVerification(String name) {
        this.name = name;
    }
    @Override
    public void run() {
        System.out.println("\n[Thread] Voter Verification in progress for: " + name);
        System.out.println("[Thread] Voter ID being generated...");
        System.out.println("[Thread] Verification complete!");
    }
}
public class Q25_VotingEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        try {
            if (age < 0) {
                throw new ArithmeticException("Age cannot be negative.");
            }
            if (age < 18) {
                throw new UnderAgeException("You are under 18. Not eligible to vote.");
            }
            System.out.println("Eligible to vote!");
            new VoterVerification(name).start();
        } catch (UnderAgeException e) {
            System.out.println("Eligibility Error: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Input Error: " + e.getMessage());
        } finally {
            System.out.println("Eligibility check complete.");
        }
        sc.close();
    }
}
