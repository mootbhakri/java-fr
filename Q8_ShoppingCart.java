import java.util.Scanner;
class Product {
    protected String productName;
    private double price;
    protected int quantity;
    public Product(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public double getPrice() {
        return price;
    }
    public void addProduct(int qty) {
        quantity += qty;
        System.out.println("Added " + qty + " units of " + productName);
    }
    public void removeProduct(int qty) {
        if (qty <= quantity) {
            quantity -= qty;
            System.out.println("Removed " + qty + " units of " + productName);
        } else {
            System.out.println("Not enough stock to remove.");
        }
    }
    public double calculateBill() {
        return price * quantity;
    }
    public void display() {
        System.out.println("Product: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: " + calculateBill());
    }
}
class DiscountProduct extends Product {
    private double discountPercent;
    public DiscountProduct(String productName, double price, int quantity, double discountPercent) {
        super(productName, price, quantity);
        this.discountPercent = discountPercent;
    }
    @Override
    public double calculateBill() {
        double total = getPrice() * quantity;
        double discount = total * discountPercent / 100;
        return total - discount;
    }
    @Override
    public void display() {
        super.display();
        System.out.println("Discount: " + discountPercent + "%");
        System.out.println("Bill after discount: " + calculateBill());
    }
}
public class Q8_ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter product name: ");
        String pname = sc.nextLine();
        System.out.print("Enter price: ");
        double price = sc.nextDouble();
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();
        System.out.print("Enter discount %: ");
        double disc = sc.nextDouble();
        sc.nextLine();
        DiscountProduct dp = new DiscountProduct(pname, price, qty, disc);
        System.out.print("Add more units: ");
        int addQty = sc.nextInt();
        dp.addProduct(addQty);
        System.out.println("\n--- Product Details ---");
        dp.display();
        sc.close();
    }
}
