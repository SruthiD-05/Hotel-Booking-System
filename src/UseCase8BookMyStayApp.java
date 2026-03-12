import java.util.*;

class Reservation {
    String reservationId;
    String guestName;
    String roomType;

    Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class BookingHistory {
    List<Reservation> history = new ArrayList<>();

    void addReservation(Reservation r) {
        history.add(r);
    }

    List<Reservation> getHistory() {
        return history;
    }
}

class BookingReportService {
    void generateReport(List<Reservation> reservations) {
        for (Reservation r : reservations) {
            System.out.println(r.reservationId + " | " + r.guestName + " | " + r.roomType);
        }
        System.out.println("Total Bookings: " + reservations.size());
    }
}

public class UseCase8BookMyStayApp {
    public static void main(String[] args) {

        BookingHistory history = new BookingHistory();

        history.addReservation(new Reservation("RES101", "Alice", "Single Room"));
        history.addReservation(new Reservation("RES102", "Bob", "Double Room"));
        history.addReservation(new Reservation("RES103", "Charlie", "Suite Room"));

        BookingReportService reportService = new BookingReportService();
        reportService.generateReport(history.getHistory());
    }
}