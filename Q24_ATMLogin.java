import java.util.Scanner;
class InvalidPinException extends Exception {
    public InvalidPinException(String message) {
        super(message);
    }
}
class LoginCheck extends Thread {
    private boolean loginSuccess;
    public LoginCheck(boolean loginSuccess) {
        this.loginSuccess = loginSuccess;
    }
    @Override
    public void run() {
        System.out.println("[Thread-Login] Login status: " + (loginSuccess ? "SUCCESS" : "FAILED"));
    }
}
class TransactionProcessing extends Thread {
    @Override
    public void run() {
        System.out.println("[Thread-Transaction] Processing transaction...");
        System.out.println("[Thread-Transaction] Transaction complete.");
    }
}
public class Q24_ATMLogin {
    static final int CORRECT_PIN = 1234;
    static void checkPin(int pin) throws InvalidPinException {
        if (pin != CORRECT_PIN) {
            throw new InvalidPinException("Incorrect PIN entered.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ATM PIN: ");
        int pin = sc.nextInt();
        try {
            checkPin(pin);
            System.out.println("Login successful!");
            new LoginCheck(true).start();
            new TransactionProcessing().start();
        } catch (InvalidPinException e) {
            System.out.println("Error: " + e.getMessage());
            new LoginCheck(false).start();
        } finally {
            System.out.println("Session closed.");
        }
        sc.close();
    }
}
