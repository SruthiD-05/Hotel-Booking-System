import java.io.*;
import java.util.*;

class Reservation implements Serializable {
    String reservationId;
    String guestName;
    String roomType;

    Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class SystemState implements Serializable {
    Map<String, Integer> inventory;
    List<Reservation> bookingHistory;

    SystemState(Map<String, Integer> inventory, List<Reservation> bookingHistory) {
        this.inventory = inventory;
        this.bookingHistory = bookingHistory;
    }
}

class PersistenceService {
    static final String FILE = "hotel_state.dat";

    void save(SystemState state) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(state);
            System.out.println("State saved.");
        } catch (Exception e) {
            System.out.println("Save failed.");
        }
    }

    SystemState load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE))) {
            System.out.println("State restored.");
            return (SystemState) ois.readObject();
        } catch (Exception e) {
            System.out.println("No valid saved state. Starting fresh.");
            return null;
        }
    }
}

public class UseCase12BookMyStayAApp {
    public static void main(String[] args) {

        PersistenceService persistence = new PersistenceService();

        SystemState state = persistence.load();

        Map<String, Integer> inventory;
        List<Reservation> history;

        if (state == null) {
            inventory = new HashMap<>();
            inventory.put("Single Room", 2);
            inventory.put("Double Room", 1);

            history = new ArrayList<>();
            history.add(new Reservation("RES101", "Alice", "Single Room"));
            history.add(new Reservation("RES102", "Bob", "Double Room"));
        } else {
            inventory = state.inventory;
            history = state.bookingHistory;
        }

        System.out.println("Inventory: " + inventory);

        for (Reservation r : history) {
            System.out.println(r.reservationId + " " + r.guestName + " " + r.roomType);
        }

        persistence.save(new SystemState(inventory, history));
    }
}