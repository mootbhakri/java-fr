import java.util.Scanner;
class Animal {
    public void makeSound() {
        System.out.println("Animal makes a sound.");
    }
}
class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog says: Woof!");
    }
}
class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Cat says: Meow!");
    }
}
public class Q12_MethodOverriding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter animal type (dog/cat/other): ");
        String type = sc.nextLine().toLowerCase();
        Animal animal;
        if (type.equals("dog")) {
            animal = new Dog();
        } else if (type.equals("cat")) {
            animal = new Cat();
        } else {
            animal = new Animal();
        }
        System.out.println("\n--- Sound Demo ---");
        animal.makeSound();
        Animal dog = new Dog();
        Animal cat = new Cat();
        System.out.println("\n--- Runtime Polymorphism ---");
        dog.makeSound();
        cat.makeSound();
        sc.close();
    }
}
