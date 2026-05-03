import java.util.Scanner;
class SeatNotAvailableException extends Exception {
    public SeatNotAvailableException(String message) {
        super(message);
    }
}
class BookingConfirmation extends Thread {
    private int seats;
    public BookingConfirmation(int seats) {
        this.seats = seats;
    }
    @Override
    public void run() {
        System.out.println("\n[Thread] Booking Confirmation: " + seats + " seat(s) reserved successfully!");
    }
}
public class Q23_RailwayReservation {
    static int availableSeats = 50;
    static void bookSeats(int requested) throws SeatNotAvailableException {
        if (requested > availableSeats) {
            throw new SeatNotAvailableException("Only " + availableSeats + " seats available. Requested: " + requested);
        }
        availableSeats -= requested;
        System.out.println("Booking confirmed for " + requested + " seat(s).");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Available Seats: " + availableSeats);
        System.out.print("Enter number of seats to book: ");
        int seats = sc.nextInt();
        try {
            bookSeats(seats);
            new BookingConfirmation(seats).start();
        } catch (SeatNotAvailableException e) {
            System.out.println("Booking Failed: " + e.getMessage());
        }
        sc.close();
    }
}
