import java.util.Scanner;
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
class TransactionHistory extends Thread {
    private double balance;
    private double amount;
    public TransactionHistory(double balance, double amount) {
        this.balance = balance;
        this.amount = amount;
    }
    @Override
    public void run() {
        System.out.println("\n[Thread] Transaction History:");
        System.out.println("Opening Balance: Rs." + balance);
        System.out.println("Withdrawal Requested: Rs." + amount);
        System.out.println("Closing Balance: Rs." + (balance - amount));
    }
}
public class Q21_BankWithdrawal {
    static void withdraw(double balance, double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance! Available: Rs." + balance);
        }
        System.out.println("Withdrawal of Rs." + amount + " successful.");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account balance: ");
        double balance = sc.nextDouble();
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();
        try {
            withdraw(balance, amount);
            TransactionHistory t = new TransactionHistory(balance, amount);
            t.start();
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction process completed.");
        }
        sc.close();
    }
}
