import java.util.*;

class InvalidBookingException extends Exception {
    InvalidBookingException(String message) {
        super(message);
    }
}

class Reservation {
    String guestName;
    String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class InventoryService {
    Map<String, Integer> inventory = new HashMap<>();

    InventoryService() {
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    void validateRoomType(String roomType) throws InvalidBookingException {
        if (!inventory.containsKey(roomType)) {
            throw new InvalidBookingException("Invalid room type: " + roomType);
        }
    }

    void allocateRoom(String roomType) throws InvalidBookingException {
        int available = inventory.get(roomType);
        if (available <= 0) {
            throw new InvalidBookingException("No rooms available for: " + roomType);
        }
        inventory.put(roomType, available - 1);
    }
}

class BookingService {
    InventoryService inventory;

    BookingService(InventoryService inventory) {
        this.inventory = inventory;
    }

    void processBooking(Reservation r) {
        try {
            inventory.validateRoomType(r.roomType);
            inventory.allocateRoom(r.roomType);
            System.out.println("Booking confirmed for " + r.guestName + " in " + r.roomType);
        } catch (InvalidBookingException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }
    }
}

public class UseCase9BookMyStayApp {
    public static void main(String[] args) {

        InventoryService inventory = new InventoryService();
        BookingService bookingService = new BookingService(inventory);

        bookingService.processBooking(new Reservation("Alice", "Single Room"));
        bookingService.processBooking(new Reservation("Bob", "Luxury Room"));
        bookingService.processBooking(new Reservation("Charlie", "Suite Room"));
        bookingService.processBooking(new Reservation("David", "Suite Room"));
    }
}