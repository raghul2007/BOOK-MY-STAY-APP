import java.util.*;

// Reservation class (same core model, unchanged)
class Reservation {
    private String reservationId;
    private String guestName;
    private double totalCost;

    public Reservation(String reservationId, String guestName, double totalCost) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.totalCost = totalCost;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public double getTotalCost() {
        return totalCost;
    }

    @Override
    public String toString() {
        return "Reservation ID: " + reservationId +
                ", Guest: " + guestName +
                ", Total Cost: ₹" + totalCost;
    }
}

// Booking History (stores confirmed reservations)
class BookingHistory {
    private List<Reservation> confirmedBookings;

    public BookingHistory() {
        confirmedBookings = new ArrayList<>();
    }

    // Add confirmed reservation
    public void addReservation(Reservation reservation) {
        confirmedBookings.add(reservation);
    }

    // Retrieve all bookings (read-only copy for safety)
    public List<Reservation> getAllReservations() {
        return new ArrayList<>(confirmedBookings);
    }
}

// Reporting Service (separate from storage)
class BookingReportService {

    // Print all bookings
    public void printAllBookings(List<Reservation> reservations) {
        System.out.println("=== Booking History ===");
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    // Generate summary report
    public void generateSummaryReport(List<Reservation> reservations) {
        int totalBookings = reservations.size();
        double totalRevenue = 0;

        for (Reservation r : reservations) {
            totalRevenue += r.getTotalCost();
        }

        System.out.println("\n=== Summary Report ===");
        System.out.println("Total Bookings: " + totalBookings);
        System.out.println("Total Revenue: ₹" + totalRevenue);
    }

    // Find booking by ID
    public void findBookingById(List<Reservation> reservations, String id) {
        for (Reservation r : reservations) {
            if (r.getReservationId().equals(id)) {
                System.out.println("\nBooking Found:");
                System.out.println(r);
                return;
            }
        }
        System.out.println("\nBooking not found for ID: " + id);
    }
}

// Main class to demonstrate functionality
public class HotelBookingSystem {
    public static void main(String[] args) {

        // Booking history and reporting service
        BookingHistory history = new BookingHistory();
        BookingReportService reportService = new BookingReportService();

        // Simulating confirmed bookings
        Reservation r1 = new Reservation("R101", "Alice", 7000);
        Reservation r2 = new Reservation("R102", "Bob", 5000);
        Reservation r3 = new Reservation("R103", "Charlie", 8500);

        // Flow: confirmed bookings added to history
        history.addReservation(r1);
        history.addReservation(r2);
        history.addReservation(r3);

        // Admin retrieves booking history
        List<Reservation> bookings = history.getAllReservations();

        // Generate reports
        reportService.printAllBookings(bookings);
        reportService.generateSummaryReport(bookings);
        reportService.findBookingById(bookings, "R102");
    }
}
