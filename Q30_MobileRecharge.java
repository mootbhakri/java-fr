import java.util.Scanner;
class InvalidRechargeException extends Exception {
    public InvalidRechargeException(String message) {
        super(message);
    }
}
class RechargeProcessing extends Thread {
    private double amount;
    public RechargeProcessing(double amount) {
        this.amount = amount;
    }
    @Override
    public void run() {
        System.out.println("[Thread-Recharge] Processing recharge of Rs." + amount + "...");
        System.out.println("[Thread-Recharge] Recharge successful!");
    }
}
class SMSConfirmation extends Thread {
    private double amount;
    public SMSConfirmation(double amount) {
        this.amount = amount;
    }
    @Override
    public void run() {
        System.out.println("[Thread-SMS] Sending SMS: Your recharge of Rs." + amount + " is confirmed.");
    }
}
public class Q30_MobileRecharge {
    static final double MINIMUM_RECHARGE = 10.0;
    static void validateRecharge(double amount) throws InvalidRechargeException {
        if (amount < MINIMUM_RECHARGE) {
            throw new InvalidRechargeException("Minimum recharge is Rs." + MINIMUM_RECHARGE);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter recharge amount: ");
        double amount = sc.nextDouble();
        try {
            validateRecharge(amount);
            System.out.println("Recharge initiated...");
            new RechargeProcessing(amount).start();
            new SMSConfirmation(amount).start();
        } catch (InvalidRechargeException e) {
            System.out.println("Recharge Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        } finally {
            System.out.println("Recharge session ended.");
        }
        sc.close();
    }
}
