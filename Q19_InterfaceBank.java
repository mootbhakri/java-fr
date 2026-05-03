import java.util.Scanner;
interface Bank {
    void deposit();
    void withdraw();
}
class CustomerAccount implements Bank {
    private String accountHolder;
    private double balance;
    public CustomerAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    @Override
    public void deposit() {
        System.out.println(accountHolder + ": Deposit successful. Balance: Rs." + balance);
    }
    @Override
    public void withdraw() {
        System.out.println(accountHolder + ": Withdrawal successful. Balance: Rs." + balance);
    }
}
public class Q19_InterfaceBank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();
        CustomerAccount ca = new CustomerAccount(name, balance);
        System.out.println("\n--- Bank Operations ---");
        ca.deposit();
        ca.withdraw();
        sc.close();
    }
}
