import java.util.*;

public class BookingSystem {

    // Inventory (Room Type -> Available Count)
    private static Map<String, Integer> inventory = new HashMap<>();

    // Booking storage (Booking ID -> Room Type)
    private static Map<String, String> bookings = new HashMap<>();

    // Rollback stack (stores released room IDs)
    private static Stack<String> rollbackStack = new Stack<>();

    // Initialize inventory
    static {
        inventory.put("Standard", 10);
        inventory.put("Deluxe", 5);
        inventory.put("Suite", 2);
    }

    // Custom Exception
    static class BookingException extends Exception {
        public BookingException(String message) {
            super(message);
        }
    }

    // BOOK ROOM
    public static void bookRoom(String bookingId, String roomType) {
        try {
            if (!inventory.containsKey(roomType)) {
                throw new BookingException("Invalid room type.");
            }

            int available = inventory.get(roomType);

            if (available <= 0) {
                throw new BookingException("No rooms available.");
            }

            // Allocate room
            inventory.put(roomType, available - 1);
            bookings.put(bookingId, roomType);

            System.out.println("Booking confirmed: " + bookingId + " (" + roomType + ")");

        } catch (BookingException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }
    }

    // CANCEL BOOKING (ROLLBACK)
    public static void cancelBooking(String bookingId) {
        try {
            // Validate booking exists
            if (!bookings.containsKey(bookingId)) {
                throw new BookingException("Booking does not exist or already cancelled.");
            }

            // Get room type
            String roomType = bookings.get(bookingId);

            // Step 1: Push to rollback stack (LIFO)
            rollbackStack.push(bookingId);

            // Step 2: Restore inventory
            inventory.put(roomType, inventory.get(roomType) + 1);

            // Step 3: Remove booking
            bookings.remove(bookingId);

            System.out.println("Booking cancelled: " + bookingId);

        } catch (BookingException e) {
            System.out.println("Cancellation failed: " + e.getMessage());
        }
    }

    // DISPLAY INVENTORY
    public static void displayInventory() {
        System.out.println("\nCurrent Inventory:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    // DISPLAY BOOKINGS
    public static void displayBookings() {
        System.out.println("\nActive Bookings:");
        if (bookings.isEmpty()) {
            System.out.println("No active bookings.");
        } else {
            for (Map.Entry<String, String> entry : bookings.entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
    }

    // DISPLAY ROLLBACK STACK
    public static void displayRollbackStack() {
        System.out.println("\nRollback Stack (Recent Cancellations): " + rollbackStack);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        displayInventory();

        // Create bookings
        bookRoom("B101", "Deluxe");
        bookRoom("B102", "Suite");

        displayBookings();
        displayInventory();

        // Cancel booking
        cancelBooking("B101");

        // Invalid cancellation
        cancelBooking("B999");

        displayBookings();
        displayInventory();
        displayRollbackStack();
    }
}