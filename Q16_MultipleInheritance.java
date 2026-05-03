import java.util.Scanner;
interface Camera {
    void takePhoto();
}
interface GPS {
    void navigate();
}
class SmartPhone implements Camera, GPS {
    private String brand;
    public SmartPhone(String brand) {
        this.brand = brand;
    }
    @Override
    public void takePhoto() {
        System.out.println(brand + ": Photo taken!");
    }
    @Override
    public void navigate() {
        System.out.println(brand + ": Navigating to destination...");
    }
    public void display() {
        System.out.println("SmartPhone Brand: " + brand);
    }
}
public class Q16_MultipleInheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter smartphone brand: ");
        String brand = sc.nextLine();
        SmartPhone sp = new SmartPhone(brand);
        sp.display();
        sp.takePhoto();
        sp.navigate();
        sc.close();
    }
}
