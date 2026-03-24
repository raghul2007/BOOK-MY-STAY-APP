import java.util.*;

// Main Class
public class BookingSystem {

    // Shared Inventory (Room Type -> Available Count)
    private static Map<String, Integer> inventory = new HashMap<>();

    // Shared Booking Queue
    private static Queue<String> bookingQueue = new LinkedList<>();

    // Lock object for synchronization
    private static final Object lock = new Object();

    // Initialize inventory
    static {
        inventory.put("Standard", 2);
        inventory.put("Deluxe", 2);
    }

    // Add booking request (Producer)
    public static void addBookingRequest(String request) {
        synchronized (bookingQueue) {
            bookingQueue.add(request);
            System.out.println("Request added: " + request);
        }
    }

    // Process booking request (Consumer - Thread)
    static class BookingProcessor extends Thread {

        public void run() {
            while (true) {
                String request;

                // Get request safely
                synchronized (bookingQueue) {
                    if (bookingQueue.isEmpty()) {
                        break;
                    }
                    request = bookingQueue.poll();
                }

                processRequest(request);
            }
        }

        private void processRequest(String request) {
            String[] parts = request.split("-");
            String bookingId = parts[0];
            String roomType = parts[1];

            // Critical Section (Inventory update)
            synchronized (lock) {
                int available = inventory.getOrDefault(roomType, 0);

                if (available > 0) {
                    inventory.put(roomType, available - 1);
                    System.out.println(Thread.currentThread().getName() +
                            " booked " + roomType + " for " + bookingId);
                } else {
                    System.out.println(Thread.currentThread().getName() +
                            " failed for " + bookingId + " (No rooms available)");
                }
            }
        }
    }

    // Display final inventory
    public static void displayInventory() {
        System.out.println("\nFinal Inventory:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    // Main Method
    public static void main(String[] args) throws InterruptedException {

        // Simulate multiple booking requests
        addBookingRequest("B1-Deluxe");
        addBookingRequest("B2-Deluxe");
        addBookingRequest("B3-Deluxe");
        addBookingRequest("B4-Standard");
        addBookingRequest("B5-Standard");

        // Create multiple threads (Guests)
        Thread t1 = new BookingProcessor();
        Thread t2 = new BookingProcessor();
        Thread t3 = new BookingProcessor();

        // Start threads
        t1.start();
        t2.start();
        t3.start();

        // Wait for completion
        t1.join();
        t2.join();
        t3.join();

        // Show final state
        displayInventory();
    }
}