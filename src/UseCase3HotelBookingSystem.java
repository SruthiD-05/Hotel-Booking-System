import java.util.HashMap;
import java.util.Map;

/**
 * RoomInventory class manages the availability of rooms
 * using a centralized HashMap.
 */
class HotelBookingSystem {

    private HashMap<String, Integer> inventory;

    // Constructor initializes room availability
    public HotelBookingSystem() {
        inventory = new HashMap<>();

        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 2);
    }

    // Method to get availability of a specific room type
    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    // Method to update availability
    public void updateAvailability(String roomType, int newCount) {
        inventory.put(roomType, newCount);
    }

    // Method to display the entire inventory
    public void displayInventory() {
        System.out.println("Current Room Inventory:");

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue() + " rooms available");
        }
    }
}

/**
 * Application entry point for Use Case 3
 */
public class UseCase3HotelBookingSystem {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   Book My Stay - Hotel System   ");
        System.out.println("           Version 3.1           ");
        System.out.println("=================================\n");

        // Initialize inventory
        HotelBookingSystem inventory = new  HotelBookingSystem ();

        // Display initial inventory
        inventory.displayInventory();

        System.out.println("\nChecking availability of Double Room:");
        System.out.println("Available: " + inventory.getAvailability("Double Room"));

        // Update inventory
        System.out.println("\nUpdating Double Room availability...");
        inventory.updateAvailability("Double Room", 2);

        System.out.println("\nUpdated Inventory:");
        inventory.displayInventory();

        System.out.println("\nApplication execution completed.");
    }
}