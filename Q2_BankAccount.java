import java.util.Scanner;
abstract class BankAccount {
    protected String accountHolder;
    protected String accountNumber;
    private double balance;
    public BankAccount(String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    public abstract void withdraw(double amount);
    protected double getBalance() {
        return balance;
    }
    protected void setBalance(double balance) {
        this.balance = balance;
    }
    public void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}
class SavingsAccount extends BankAccount {
    private double minimumBalance;
    public SavingsAccount(String accountHolder, String accountNumber, double balance) {
        super(accountHolder, accountNumber, balance);
        this.minimumBalance = 500;
    }
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (getBalance() - amount < minimumBalance) {
            System.out.println("Cannot withdraw. Minimum balance of " + minimumBalance + " must be maintained.");
        } else {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn: " + amount);
        }
    }
}
public class Q2_BankAccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();
        SavingsAccount sa = new SavingsAccount(name, accNo, balance);
        System.out.print("Enter deposit amount: ");
        double dep = sc.nextDouble();
        sa.deposit(dep);
        System.out.print("Enter withdrawal amount: ");
        double wit = sc.nextDouble();
        sa.withdraw(wit);
        System.out.println("\n--- Account Details ---");
        sa.display();
        sc.close();
    }
}
