import java.util.*;

class Reservation {
    String guestName;
    String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class BookingRequestQueue {
    Queue<Reservation> queue = new LinkedList<>();

    void addRequest(Reservation r) {
        queue.offer(r);
    }

    Reservation getNextRequest() {
        return queue.poll();
    }

    boolean hasRequests() {
        return !queue.isEmpty();
    }
}

class InventoryService {
    HashMap<String, Integer> inventory = new HashMap<>();

    InventoryService() {
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 2);
        inventory.put("Suite Room", 1);
    }

    int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    void decrement(String roomType) {
        inventory.put(roomType, inventory.get(roomType) - 1);
    }
}

class BookingService {
    HashMap<String, Set<String>> allocatedRooms = new HashMap<>();
    Set<String> usedRoomIds = new HashSet<>();
    InventoryService inventory;
    int roomCounter = 1;

    BookingService(InventoryService inventory) {
        this.inventory = inventory;
    }

    void processReservation(Reservation r) {
        if (inventory.getAvailability(r.roomType) <= 0) {
            System.out.println("No rooms available for " + r.roomType);
            return;
        }

        String roomId = r.roomType.replaceAll(" ", "").substring(0, 2).toUpperCase() + roomCounter++;
        while (usedRoomIds.contains(roomId)) {
            roomId = r.roomType.replaceAll(" ", "").substring(0, 2).toUpperCase() + roomCounter++;
        }

        usedRoomIds.add(roomId);

        allocatedRooms.putIfAbsent(r.roomType, new HashSet<>());
        allocatedRooms.get(r.roomType).add(roomId);

        inventory.decrement(r.roomType);

        System.out.println("Reservation Confirmed -> Guest: " + r.guestName + " | Room: " + roomId);
    }
}

public class UseCase6HotelBookingSystem {
    public static void main(String[] args) {

        BookingRequestQueue queue = new BookingRequestQueue();

        queue.addRequest(new Reservation("Alice", "Single Room"));
        queue.addRequest(new Reservation("Bob", "Double Room"));
        queue.addRequest(new Reservation("Charlie", "Suite Room"));
        queue.addRequest(new Reservation("David", "Single Room"));

        InventoryService inventory = new InventoryService();
        BookingService bookingService = new BookingService(inventory);

        while (queue.hasRequests()) {
            Reservation r = queue.getNextRequest();
            bookingService.processReservation(r);
        }
    }
}