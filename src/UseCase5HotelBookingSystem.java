import java.util.*;

abstract class Room {
    protected String roomType;
    protected double price;
    protected String amenities;

    public Room(String roomType, double price, String amenities) {
        this.roomType = roomType;
        this.price = price;
        this.amenities = amenities;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }

    public String getAmenities() {
        return amenities;
    }

    public void displayDetails() {
        System.out.println("Room Type: " + roomType);
        System.out.println("Price: ₹" + price + " per night");
        System.out.println("Amenities: " + amenities);
    }
}

class SingleRoom extends Room {
    public SingleRoom() {
        super("Single Room", 2000, "1 Bed, WiFi, TV");
    }
}

class DoubleRoom extends Room {
    public DoubleRoom() {
        super("Double Room", 3500, "2 Beds, WiFi, TV, AC");
    }
}

class SuiteRoom extends Room {
    public SuiteRoom() {
        super("Suite Room", 6000, "King Bed, WiFi, TV, AC, Mini Bar");
    }
}

class RoomInventory {
    private HashMap<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 5);
        inventory.put("Double Room", 0);
        inventory.put("Suite Room", 2);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }
}

class SearchService {
    public void searchAvailableRooms(RoomInventory inventory, List<Room> rooms) {
        for (Room room : rooms) {
            int availability = inventory.getAvailability(room.getRoomType());
            if (availability > 0) {
                room.displayDetails();
                System.out.println("Available Rooms: " + availability);
                System.out.println("-----------------------");
            }
        }
    }
}

public class UseCase5HotelBookingSystem {
    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        List<Room> rooms = new ArrayList<>();
        rooms.add(new SingleRoom());
        rooms.add(new DoubleRoom());
        rooms.add(new SuiteRoom());

        SearchService searchService = new SearchService();
        searchService.searchAvailableRooms(inventory, rooms);
    }
}