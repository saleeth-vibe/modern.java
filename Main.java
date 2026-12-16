import java.util.Scanner;

public class Solution {

    static int square(int n) {
        return n * n;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println(square(n));
        scanner.close();
    }
}
import java.util.Scanner;

public class RailwayBooking {

    static String[] passengers = new String[5];
    static int count = 0;
    static int availableSeats = 5;

    static void bookTicket(String name) {
        if (availableSeats > 0) {
            passengers[count] = name;
            count++;
            availableSeats--;

            System.out.println("Ticket booked successfully!");
        } else {
            System.out.println("No seats available!");
        }
    }

    static void viewBookings() {
        if (count == 0) {
            System.out.println("No bookings found!");
            return;
        }

        System.out.println("\n===== PASSENGER LIST =====");

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + passengers[i]);
        }
    }

    static void cancelTicket(String name) {
        for (int i = 0; i < count; i++) {

            if (passengers[i].equalsIgnoreCase(name)) {

                for (int j = i; j < count - 1; j++) {
                    passengers[j] = passengers[j + 1];
                }

                count--;
                availableSeats++;

                System.out.println("Ticket cancelled!");
                return;
            }
        }

        System.out.println("Passenger not found!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== RAILWAY BOOKING =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Bookings");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Available Seats");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Passenger name: ");
                    String name = sc.nextLine();
                    bookTicket(name);
                    break;

                case 2:
                    viewBookings();
                    break;

                case 3:
                    System.out.print("Enter passenger name: ");
                    String cancelName = sc.nextLine();
                    cancelTicket(cancelName);
                    break;

                case 4:
                    System.out.println("Available seats: " + availableSeats);
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}

import java.util.Scanner;

public class FoodDelivery {

    static String[] foodItems = {
        "Burger", "Pizza", "Biryani", "Sandwich"
    };

    static double[] prices = {
        120, 250, 180, 100
    };

    static double total = 0;
    static int orderCount = 0;

    static void showMenu() {
        System.out.println("\n===== FOOD MENU =====");

        for (int i = 0; i < foodItems.length; i++) {
            System.out.println(
                (i + 1) + ". " + foodItems[i] + " - ₹" + prices[i]
            );
        }
    }

    static void orderFood(int choice, int quantity) {

        if (choice < 1 || choice > foodItems.length || quantity <= 0) {
            System.out.println("Invalid order!");
            return;
        }

        double amount = prices[choice - 1] * quantity;
        total += amount;
        orderCount++;

        System.out.println("Order placed successfully!");
        System.out.println("Amount: ₹" + amount);
    }

    static void showBill() {
        System.out.println("\n===== FINAL BILL =====");
        System.out.println("Total items ordered: " + orderCount);
        System.out.println("Total amount: ₹" + total);
        System.out.println("Delivery charge: ₹30");
        System.out.println("Final amount: ₹" + (total + 30));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== FOOD DELIVERY =====");
            System.out.println("1. View Food Menu");
            System.out.println("2. Order Food");
            System.out.println("3. View Bill");
            System.out.println("4. Track Order");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    showMenu();
                    break;

                case 2:
                    showMenu();

                    System.out.print("Select food number: ");
                    int foodChoice = sc.nextInt();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    orderFood(foodChoice, quantity);
                    break;

                case 3:
                    showBill();
                    break;

                case 4:
                    if (orderCount > 0) {
                        System.out.println("Order Status: Preparing your food!");
                    } else {
                        System.out.println("No orders placed yet!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for ordering!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
