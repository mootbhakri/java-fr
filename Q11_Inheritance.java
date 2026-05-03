import java.util.Scanner;
class Vehicle {
    double speed;
    String fuelType;
    public Vehicle(double speed, String fuelType) {
        this.speed = speed;
        this.fuelType = fuelType;
    }
    public void displayDetails() {
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Fuel Type: " + fuelType);
    }
}
class Car extends Vehicle {
    String brand;
    public Car(double speed, String fuelType, String brand) {
        super(speed, fuelType);
        this.brand = brand;
    }
    @Override
    public void displayDetails() {
        System.out.println("Brand: " + brand);
        super.displayDetails();
    }
}
public class Q11_Inheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter car brand: ");
        String brand = sc.nextLine();
        System.out.print("Enter speed: ");
        double speed = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter fuel type: ");
        String fuel = sc.nextLine();
        Car car = new Car(speed, fuel, brand);
        System.out.println("\n--- Vehicle Details ---");
        car.displayDetails();
        sc.close();
    }
}
