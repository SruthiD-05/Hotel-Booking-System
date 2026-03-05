import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Hotel Booking Management System");
        System.out.println("Select Use Case to Run:");
        System.out.println("1. UC1");
        System.out.println("2. UC2");
        System.out.println("3. UC3");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                UseCase1HotelBookingApp.main(null);
                break;

            case 2:
                UseCase2HotelBookingApp.main(null);
                break;

            case 3:
                UseCase3HotelBookingApp.main(null);
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}