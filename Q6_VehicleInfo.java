import java.util.Scanner;
class Vehicle {
    protected String modelName;
    private double speed;
    public Vehicle(String modelName, double speed) {
        this.modelName = modelName;
        this.speed = speed;
    }
    public void setSpeed(double speed) {
        this.speed = speed;
    }
    public double getSpeed() {
        return speed;
    }
    public void start() {
        System.out.println(modelName + " has started.");
    }
    public void stop() {
        System.out.println(modelName + " has stopped.");
    }
    public void display() {
        System.out.println("Model: " + modelName);
        System.out.println("Speed: " + speed + " km/h");
    }
}
class Car extends Vehicle {
    private String brand;
    public Car(String modelName, double speed, String brand) {
        super(modelName, speed);
        this.brand = brand;
    }
    @Override
    public void display() {
        System.out.println("--- Car ---");
        System.out.println("Brand: " + brand);
        super.display();
    }
}
class Bike extends Vehicle {
    private String type;
    public Bike(String modelName, double speed, String type) {
        super(modelName, speed);
        this.type = type;
    }
    @Override
    public void display() {
        System.out.println("--- Bike ---");
        System.out.println("Type: " + type);
        super.display();
    }
}
public class Q6_VehicleInfo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter car model: ");
        String cmodel = sc.nextLine();
        System.out.print("Enter car speed: ");
        double cspeed = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter car brand: ");
        String brand = sc.nextLine();
        System.out.print("Enter bike model: ");
        String bmodel = sc.nextLine();
        System.out.print("Enter bike speed: ");
        double bspeed = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter bike type: ");
        String btype = sc.nextLine();
        Car car = new Car(cmodel, cspeed, brand);
        Bike bike = new Bike(bmodel, bspeed, btype);
        car.start();
        car.display();
        car.stop();
        bike.start();
        bike.display();
        bike.stop();
        sc.close();
    }
}
