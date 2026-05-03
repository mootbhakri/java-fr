import java.util.Scanner;
class RechargePlan {
    protected String planName;
    protected int validity;
    private double amount;
    public RechargePlan(String planName, int validity, double amount) {
        this.planName = planName;
        this.validity = validity;
        this.amount = amount;
    }
    protected double getAmount() {
        return amount;
    }
    public void displayPlanDetails() {
        System.out.println("Plan Name: " + planName);
        System.out.println("Validity: " + validity + " days");
        System.out.println("Amount: Rs." + amount);
    }
    public void rechargeBenefits() {
        System.out.println("Benefits: Standard calls + 1GB/day data");
    }
}
class SpecialPlan extends RechargePlan {
    private String offerDescription;
    public SpecialPlan(String planName, int validity, double amount, String offerDescription) {
        super(planName, validity, amount);
        this.offerDescription = offerDescription;
    }
    @Override
    public void rechargeBenefits() {
        System.out.println("Special Benefits: Unlimited calls + 2GB/day + " + offerDescription);
    }
    @Override
    public void displayPlanDetails() {
        super.displayPlanDetails();
        System.out.println("Offer: " + offerDescription);
    }
}
public class Q9_MobileRecharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter plan name: ");
        String pname = sc.nextLine();
        System.out.print("Enter validity (days): ");
        int validity = sc.nextInt();
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter special offer description: ");
        String offer = sc.nextLine();
        RechargePlan rp = new RechargePlan(pname, validity, amount);
        System.out.println("\n--- Standard Plan ---");
        rp.displayPlanDetails();
        rp.rechargeBenefits();
        SpecialPlan sp = new SpecialPlan("Super " + pname, validity + 10, amount + 50, offer);
        System.out.println("\n--- Special Plan ---");
        sp.displayPlanDetails();
        sp.rechargeBenefits();
        sc.close();
    }
}
