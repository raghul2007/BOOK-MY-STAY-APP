import java.util.*;

// Main Class
public class BookingSystem {

    // Inventory storage
    private static Map<String, Integer> inventory = new HashMap<>();

    // Static block to initialize data
    static {
        inventory.put("Standard", 10);
        inventory.put("Deluxe", 5);
        inventory.put("Suite", 2);
    }

    // Custom Exception - Invalid Room Type
    static class InvalidRoomTypeException extends Exception {
        public InvalidRoomTypeException(String message) {
            super(message);
        }
    }

    // Custom Exception - Insufficient Rooms
    static class InsufficientRoomsException extends Exception {
        public InsufficientRoomsException(String message) {
            super(message);
        }
    }

    // Validator Method (Fail-Fast)
    public static void validate(String roomType, int available, int requested)
            throws InvalidRoomTypeException, InsufficientRoomsException {

        if (roomType == null || roomType.trim().isEmpty()) {
            throw new InvalidRoomTypeException("Room type cannot be empty.");
        }

        if (requested <= 0) {
            throw new IllegalArgumentException("Requested rooms must be greater than 0.");
        }

        if (requested > available) {
            throw new InsufficientRoomsException("Not enough rooms available.");
        }
    }

    // Booking Method
    public static void bookRoom(String roomType, int requested) {
        try {
            // Check valid room type
            if (!inventory.containsKey(roomType)) {
                throw new InvalidRoomTypeException("Invalid room type: " + roomType);
            }

            int available = inventory.get(roomType);

            // Validate input
            validate(roomType, available, requested);

            // Update inventory safely
            inventory.put(roomType, available - requested);

            System.out.println("✅ Booking successful for " + requested + " " + roomType + " room(s).");

        } catch (InvalidRoomTypeException | InsufficientRoomsException | IllegalArgumentException e) {
            System.out.println("❌ Booking failed: " + e.getMessage());
        }
    }

    // Display Inventory
    public static void displayInventory() {
        System.out.println("\nCurrent Room Availability:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    // Main Method
    public static void main(String[] args) {

        displayInventory();

        // Test cases
        bookRoom("Deluxe", 3);     // valid
        bookRoom("Suite", 5);      // insufficient
        bookRoom("", 2);           // invalid input
        bookRoom("Standard", -1);  // invalid number
        bookRoom("Premium", 1);    // invalid type

        displayInventory();
    }
}