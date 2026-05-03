import java.util.Scanner;
class SlotUnavailableException extends Exception {
    public SlotUnavailableException(String message) {
        super(message);
    }
}
class AppointmentConfirmation extends Thread {
    private int slot;
    public AppointmentConfirmation(int slot) {
        this.slot = slot;
    }
    @Override
    public void run() {
        System.out.println("\n[Thread] Appointment Confirmation:");
        System.out.println("Slot " + slot + " booked successfully.");
        System.out.println("Please arrive 15 minutes before your appointment.");
    }
}
public class Q29_HospitalAppointment {
    static boolean[] slots = {true, false, true, false, true};
    static void bookAppointment(int slot) throws SlotUnavailableException {
        if (slot < 1 || slot > slots.length) {
            throw new SlotUnavailableException("Invalid slot number.");
        }
        if (!slots[slot - 1]) {
            throw new SlotUnavailableException("Slot " + slot + " is not available.");
        }
        slots[slot - 1] = false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Available slots: 1, 3, 5");
        System.out.print("Enter slot number to book (1-5): ");
        int slot = sc.nextInt();
        try {
            bookAppointment(slot);
            System.out.println("Slot " + slot + " booked.");
            new AppointmentConfirmation(slot).start();
        } catch (SlotUnavailableException e) {
            System.out.println("Booking Error: " + e.getMessage());
        }
        sc.close();
    }
}
