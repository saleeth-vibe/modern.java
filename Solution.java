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

public class ShoppingCart {

    static String[] products = new String[10];
    static double[] prices = new double[10];
    static int count = 0;

    static void addProduct(String name, double price) {
        if (price <= 0 || count == products.length) {
            System.out.println("Invalid price or cart is full!");
            return;
        }

        products[count] = name;
        prices[count] = price;
        count++;

        System.out.println("Product added successfully!");
    }

    static void viewCart() {
        if (count == 0) {
            System.out.println("Your cart is empty!");
            return;
        }

        System.out.println("\n===== YOUR CART =====");

        for (int i = 0; i < count; i++) {
            System.out.println(
                (i + 1) + ". " + products[i] + " - ₹" + prices[i]
            );
        }
    }

    static void removeProduct(String name) {
        for (int i = 0; i < count; i++) {

            if (products[i].equalsIgnoreCase(name)) {

                for (int j = i; j < count - 1; j++) {
                    products[j] = products[j + 1];
                    prices[j] = prices[j + 1];
                }

                count--;
                System.out.println("Product removed!");
                return;
            }
        }

        System.out.println("Product not found!");
    }

    static void checkout() {
        double total = 0;

        for (int i = 0; i < count; i++) {
            total += prices[i];
        }

        System.out.println("\n===== FINAL BILL =====");
        System.out.println("Total Amount: ₹" + total);
        System.out.println("Thank you for shopping!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== SHOPPING CART =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Cart");
            System.out.println("3. Remove Product");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter price: ₹");
                    double price = sc.nextDouble();

                    addProduct(name, price);
                    break;

                case 2:
                    viewCart();
                    break;

                case 3:
                    System.out.print("Enter product name: ");
                    String removeName = sc.nextLine();

                    removeProduct(removeName);
                    break;

                case 4:
                    checkout();
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}

import java.util.Scanner;

public class QuizCompetition {

    static int score = 0;

    static void askQuestion(
        Scanner sc, String question,
        String option1, String option2,
        String option3, int correctAnswer
    ) {
        System.out.println("\n" + question);
        System.out.println("1. " + option1);
        System.out.println("2. " + option2);
        System.out.println("3. " + option3);

        System.out.print("Your answer: ");
        int answer = sc.nextInt();

        if (answer == correctAnswer) {
            System.out.println("Correct! +10 points");
            score += 10;
        } else {
            System.out.println("Wrong answer!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== JAVA QUIZ COMPETITION =====");

        askQuestion(sc, "1. Which language runs on JVM?",
                "Python", "Java", "C", 2);

        askQuestion(sc, "2. Which keyword creates an object?",
                "class", "static", "new", 3);

        askQuestion(sc, "3. Which data type stores true or false?",
                "boolean", "int", "String", 1);

        askQuestion(sc, "4. Which loop executes at least once?",
                "for", "while", "do-while", 3);

        askQuestion(sc, "5. Which method starts Java execution?",
                "start()", "main()", "run()", 2);

        System.out.println("\n===== FINAL RESULT =====");
        System.out.println("Your Score: " + score + "/50");

        if (score == 50) {
            System.out.println("Excellent! Perfect Score!");
        } else if (score >= 30) {
            System.out.println("Good Job!");
        } else {
            System.out.println("Keep Practicing!");
        }

        sc.close();
    }
    }
