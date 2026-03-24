import java.util.*;

// Represents an optional service
class Service {
    private String name;
    private double price;

    public Service(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " (₹" + price + ")";
    }
}

// Manages add-on services for reservations
class AddOnServiceManager {
    private Map<String, List<Service>> reservationServices;

    public AddOnServiceManager() {
        reservationServices = new HashMap<>();
    }

    // Add a service to a reservation
    public void addService(String reservationId, Service service) {
        reservationServices
                .computeIfAbsent(reservationId, k -> new ArrayList<>())
                .add(service);
    }

    // Get all services for a reservation
    public List<Service> getServices(String reservationId) {
        return reservationServices.getOrDefault(reservationId, new ArrayList<>());
    }

    // Calculate total cost of services
    public double calculateTotalServiceCost(String reservationId) {
        double total = 0;
        List<Service> services = reservationServices.getOrDefault(reservationId, new ArrayList<>());

        for (Service service : services) {
            total += service.getPrice();
        }
        return total;
    }
}

// Represents a basic reservation (core booking remains unchanged)
class Reservation {
    private String reservationId;
    private String guestName;
    private double baseCost;

    public Reservation(String reservationId, String guestName, double baseCost) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.baseCost = baseCost;
    }

    public String getReservationId() {
        return reservationId;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public String getGuestName() {
        return guestName;
    }
}

// Main class to demonstrate functionality
public class HotelBookingSystem {
    public static void main(String[] args) {

        // Create reservation (core system)
        Reservation reservation = new Reservation("R101", "John Doe", 5000);

        // Create service manager
        AddOnServiceManager serviceManager = new AddOnServiceManager();

        // Create services
        Service breakfast = new Service("Breakfast", 500);
        Service spa = new Service("Spa", 1500);
        Service airportPickup = new Service("Airport Pickup", 800);

        // Guest selects services
        serviceManager.addService(reservation.getReservationId(), breakfast);
        serviceManager.addService(reservation.getReservationId(), spa);
        serviceManager.addService(reservation.getReservationId(), airportPickup);

        // Display selected services
        System.out.println("Services for Reservation ID: " + reservation.getReservationId());
        for (Service service : serviceManager.getServices(reservation.getReservationId())) {
            System.out.println("- " + service);
        }

        // Calculate total cost
        double serviceCost = serviceManager.calculateTotalServiceCost(reservation.getReservationId());
        double totalCost = reservation.getBaseCost() + serviceCost;

        System.out.println("\nBase Cost: ₹" + reservation.getBaseCost());
        System.out.println("Add-On Cost: ₹" + serviceCost);
        System.out.println("Total Cost: ₹" + totalCost);
    }
}