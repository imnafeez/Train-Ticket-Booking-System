import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int passengerId, tickets;
        String passengerName;
        double fare, totalFare;

        System.out.print("Enter Passenger ID: ");
        passengerId = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Passenger Name: ");
        passengerName = sc.nextLine();

        System.out.print("Enter Number of Tickets: ");
        tickets = sc.nextInt();

        System.out.print("Enter Fare per Ticket: ");
        fare = sc.nextDouble();

        totalFare = tickets * fare;

        System.out.println("\n----- Train Booking Receipt -----");
        System.out.println("Passenger ID   : " + passengerId);
        System.out.println("Passenger Name : " + passengerName);
        System.out.println("Tickets Booked : " + tickets);
        System.out.println("Fare per Ticket: Rs. " + fare);
        System.out.println("Total Fare     : Rs. " + totalFare);

        System.out.println("\nBooking Confirmed!");

        sc.close();
    }
}
