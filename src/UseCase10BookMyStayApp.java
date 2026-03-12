import java.util.*;

class Reservation {
    String reservationId;
    String guestName;
    String roomType;
    String roomId;

    Reservation(String reservationId, String guestName, String roomType, String roomId) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
    }
}

class InventoryService {
    Map<String, Integer> inventory = new HashMap<>();

    InventoryService() {
        inventory.put("Single Room", 1);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    void increment(String roomType) {
        inventory.put(roomType, inventory.getOrDefault(roomType, 0) + 1);
    }
}

class BookingHistory {
    Map<String, Reservation> confirmed = new HashMap<>();
    Set<String> cancelled = new HashSet<>();

    void addReservation(Reservation r) {
        confirmed.put(r.reservationId, r);
    }

    Reservation getReservation(String id) {
        return confirmed.get(id);
    }

    void markCancelled(String id) {
        cancelled.add(id);
    }

    boolean isCancelled(String id) {
        return cancelled.contains(id);
    }
}

class CancellationService {
    Stack<String> rollbackStack = new Stack<>();
    InventoryService inventory;
    BookingHistory history;

    CancellationService(InventoryService inventory, BookingHistory history) {
        this.inventory = inventory;
        this.history = history;
    }

    void cancel(String reservationId) {
        Reservation r = history.getReservation(reservationId);

        if (r == null) {
            System.out.println("Cancellation failed: Reservation not found");
            return;
        }

        if (history.isCancelled(reservationId)) {
            System.out.println("Cancellation failed: Already cancelled");
            return;
        }

        rollbackStack.push(r.roomId);
        inventory.increment(r.roomType);
        history.markCancelled(reservationId);

        System.out.println("Reservation cancelled: " + reservationId + " | Room Released: " + r.roomId);
    }
}

public class UseCase10BookMyStayApp {
    public static void main(String[] args) {

        InventoryService inventory = new InventoryService();
        BookingHistory history = new BookingHistory();

        history.addReservation(new Reservation("RES101", "Alice", "Single Room", "SR1"));
        history.addReservation(new Reservation("RES102", "Bob", "Double Room", "DR1"));

        CancellationService cancelService = new CancellationService(inventory, history);

        cancelService.cancel("RES101");
        cancelService.cancel("RES999");
        cancelService.cancel("RES101");
    }
}