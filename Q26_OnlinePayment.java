import java.util.Scanner;
class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String message) {
        super(message);
    }
}
class PaymentConfirmation implements Runnable {
    private double amount;
    public PaymentConfirmation(double amount) {
        this.amount = amount;
    }
    @Override
    public void run() {
        System.out.println("\n[Thread] Payment of Rs." + amount + " confirmed!");
        System.out.println("[Thread] Receipt generated successfully.");
    }
}
public class Q26_OnlinePayment {
    static void processPayment(double amount) throws InvalidPaymentException {
        if (amount <= 0) {
            throw new InvalidPaymentException("Invalid payment amount: Rs." + amount);
        }
        System.out.println("Processing payment of Rs." + amount + "...");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter payment amount: ");
        double amount = sc.nextDouble();
        try {
            processPayment(amount);
            Thread t = new Thread(new PaymentConfirmation(amount));
            t.start();
        } catch (InvalidPaymentException e) {
            System.out.println("Payment Error: " + e.getMessage());
        } finally {
            System.out.println("Payment gateway session ended.");
        }
        sc.close();
    }
}
