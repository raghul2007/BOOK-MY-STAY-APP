import java.io.*;
import java.util.*;

public class BookingSystem implements Serializable {

    // Inventory and bookings (state)
    private Map<String, Integer> inventory;
    private Map<String, String> bookings;

    // File for persistence
    private static final String FILE_NAME = "system_state.ser";

    // Constructor
    public BookingSystem() {
        inventory = new HashMap<>();
        bookings = new HashMap<>();

        inventory.put("Standard", 10);
        inventory.put("Deluxe", 5);
        inventory.put("Suite", 2);
    }

    // BOOK ROOM
    public void bookRoom(String bookingId, String roomType) {
        if (!inventory.containsKey(roomType)) {
            System.out.println("Invalid room type.");
            return;
        }

        int available = inventory.get(roomType);

        if (available <= 0) {
            System.out.println("No rooms available.");
            return;
        }

        inventory.put(roomType, available - 1);
        bookings.put(bookingId, roomType);

        System.out.println("Booking confirmed: " + bookingId);
    }

    // DISPLAY STATE
    public void displayState() {
        System.out.println("\nInventory:");
        for (Map.Entry<String, Integer> e : inventory.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }

        System.out.println("\nBookings:");
        if (bookings.isEmpty()) {
            System.out.println("No bookings.");
        } else {
            for (Map.Entry<String, String> e : bookings.entrySet()) {
                System.out.println(e.getKey() + " -> " + e.getValue());
            }
        }
    }

    // SAVE STATE (Serialization)
    public void saveState() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(this);
            System.out.println("\nState saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving state: " + e.getMessage());
        }
    }

    // LOAD STATE (Deserialization)
    public static BookingSystem loadState() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            BookingSystem system = (BookingSystem) ois.readObject();
            System.out.println("State loaded successfully.");
            return system;

        } catch (FileNotFoundException e) {
            System.out.println("No saved state found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading state. Starting fresh.");
        }

        return new BookingSystem(); // fallback
    }

    // MAIN METHOD
    public static void main(String[] args) {

        // Load previous state (Recovery)
        BookingSystem system = loadState();

        // Perform operations
        system.bookRoom("B101", "Deluxe");
        system.bookRoom("B102", "Suite");

        // Display current state
        system.displayState();

        // Save state before exit
        system.saveState();
    }
}