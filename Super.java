import java.util.Scanner;

public class Solution {

    static int findmax(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println("Maximum: " + findmax(a, b));
        scanner.close();
    }
}
import java.util.Scanner;

class BankAccount {

    private String accountHolder;
    private double balance;

    BankAccount(String name, double initialBalance) {
        accountHolder = name;
        balance = initialBalance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    void showDetails() {
        System.out.println("\nAccount Holder: " + accountHolder);
        System.out.println("Balance: ₹" + balance);
    }
}

public class MiniBanking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        BankAccount account = new BankAccount(name, 1000);

        int choice;

        do {
            System.out.println("\n===== MINI BANKING =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Account Details");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter amount: ");
                    account.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    account.withdraw(sc.nextDouble());
                    break;

                case 3:
                    account.showDetails();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}

import java.util.Scanner;

public class EmployeeAttendance {

    static String[] employees = new String[5];
    static boolean[] attendance = new boolean[5];
    static int count = 0;

    static void addEmployee(String name) {
        if (count < employees.length) {
            employees[count] = name;
            attendance[count] = false;
            count++;
            System.out.println("Employee added!");
        } else {
            System.out.println("Employee limit reached!");
        }
    }

    static void markAttendance(String name) {
        for (int i = 0; i < count; i++) {
            if (employees[i].equalsIgnoreCase(name)) {
                attendance[i] = true;
                System.out.println("Attendance marked!");
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    static void viewAttendance() {
        System.out.println("\n===== ATTENDANCE REPORT =====");

        for (int i = 0; i < count; i++) {
            String status = attendance[i] ? "Present" : "Absent";

            System.out.println(
                employees[i] + " : " + status
            );
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== EMPLOYEE ATTENDANCE =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View Attendance");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter employee name: ");
                    String name = sc.nextLine();
                    addEmployee(name);
                    break;

                case 2:
                    System.out.print("Enter employee name: ");
                    String empName = sc.nextLine();
                    markAttendance(empName);
                    break;

                case 3:
                    viewAttendance();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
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

public class ParkingLot {

    static String[] vehicles = new String[5];
    static int count = 0;

    static void parkVehicle(String number) {
        if (count < vehicles.length) {
            vehicles[count] = number;
            count++;
            System.out.println("Vehicle parked successfully!");
        } else {
            System.out.println("Parking lot is full!");
        }
    }

    static void removeVehicle(String number) {
        for (int i = 0; i < count; i++) {
            if (vehicles[i].equalsIgnoreCase(number)) {

                for (int j = i; j < count - 1; j++) {
                    vehicles[j] = vehicles[j + 1];
                }

                count--;
                System.out.println("Vehicle removed successfully!");
                return;
            }
        }

        System.out.println("Vehicle not found!");
    }

    static void showVehicles() {
        if (count == 0) {
            System.out.println("Parking lot is empty!");
            return;
        }

        System.out.println("\n--- Parked Vehicles ---");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + vehicles[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== PARKING LOT =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. View Vehicles");
            System.out.println("4. Available Slots");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter vehicle number: ");
                    parkVehicle(sc.nextLine());
                    break;

                case 2:
                    System.out.print("Enter vehicle number: ");
                    removeVehicle(sc.nextLine());
                    break;

                case 3:
                    showVehicles();
                    break;

                case 4:
                    System.out.println("Available slots: " + (vehicles.length - count));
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

public class EmployeeAttendance {

    static String[] employees = new String[5];
    static boolean[] attendance = new boolean[5];
    static int count = 0;

    static void addEmployee(String name) {
        if (count < employees.length) {
            employees[count] = name;
            attendance[count] = false;
            count++;
            System.out.println("Employee added!");
        } else {
            System.out.println("Employee limit reached!");
        }
    }

    static void markAttendance(String name) {
        for (int i = 0; i < count; i++) {
            if (employees[i].equalsIgnoreCase(name)) {
                attendance[i] = true;
                System.out.println("Attendance marked!");
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    static void viewAttendance() {
        System.out.println("\n===== ATTENDANCE REPORT =====");

        for (int i = 0; i < count; i++) {
            String status = attendance[i] ? "Present" : "Absent";

            System.out.println(
                employees[i] + " : " + status
            );
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== EMPLOYEE ATTENDANCE =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View Attendance");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter employee name: ");
                    String name = sc.nextLine();
                    addEmployee(name);
                    break;

                case 2:
                    System.out.print("Enter employee name: ");
                    String empName = sc.nextLine();
                    markAttendance(empName);
                    break;

                case 3:
                    viewAttendance();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
                        }

import java.util.Scanner;

public class HotelReservation {

    static String[] guests = new String[5];
    static int[] roomNumbers = new int[5];
    static int count = 0;

    static void bookRoom(String name, int room) {

        if (count == guests.length) {
            System.out.println("Hotel is fully booked!");
            return;
        }

        if (room < 1 || room > 5) {
            System.out.println("Invalid room number!");
            return;
        }

        for (int i = 0; i < count; i++) {
            if (roomNumbers[i] == room) {
                System.out.println("Room already booked!");
                return;
            }
        }

        guests[count] = name;
        roomNumbers[count] = room;
        count++;

        System.out.println("Room booked successfully!");
    }

    static void viewBookings() {

        if (count == 0) {
            System.out.println("No bookings available!");
            return;
        }

        System.out.println("\n===== HOTEL BOOKINGS =====");

        for (int i = 0; i < count; i++) {
            System.out.println(
                "Guest: " + guests[i] +
                " | Room: " + roomNumbers[i]
            );
        }
    }

    static void cancelBooking(int room) {

        for (int i = 0; i < count; i++) {

            if (roomNumbers[i] == room) {

                for (int j = i; j < count - 1; j++) {
                    guests[j] = guests[j + 1];
                    roomNumbers[j] = roomNumbers[j + 1];
                }

                count--;
                System.out.println("Booking cancelled!");
                return;
            }
        }

        System.out.println("Booking not found!");
    }

    static void availableRooms() {

        System.out.println("\n===== AVAILABLE ROOMS =====");

        for (int room = 1; room <= 5; room++) {

            boolean booked = false;

            for (int i = 0; i < count; i++) {
                if (roomNumbers[i] == room) {
                    booked = true;
                    break;
                }
            }

            if (!booked) {
                System.out.println("Room " + room + " is available");
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION =====");
            System.out.println("1. Book Room");
            System.out.println("2. View Bookings");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Available Rooms");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter guest name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter room number (1-5): ");
                    int room = sc.nextInt();

                    bookRoom(name, room);
                    break;

                case 2:
                    viewBookings();
                    break;

                case 3:
                    System.out.print("Enter room number: ");
                    int cancelRoom = sc.nextInt();

                    cancelBooking(cancelRoom);
                    break;

                case 4:
                    availableRooms();
                    break;

                case 5:
                    System.out.println("Thank you for visiting!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
                        }

import java.util.Scanner;

public class HospitalManagement {

    static String[] patients = new String[10];
    static int[] patientIds = new int[10];
    static int count = 0;

    static void addPatient(String name, int id) {
        if (count == patients.length) {
            System.out.println("Hospital record is full!");
            return;
        }

        for (int i = 0; i < count; i++) {
            if (patientIds[i] == id) {
                System.out.println("Patient ID already exists!");
                return;
            }
        }

        patients[count] = name;
        patientIds[count] = id;
        count++;

        System.out.println("Patient registered successfully!");
    }

    static void viewPatients() {
        if (count == 0) {
            System.out.println("No patient records found!");
            return;
        }

        System.out.println("\n===== PATIENT RECORDS =====");

        for (int i = 0; i < count; i++) {
            System.out.println(
                "ID: " + patientIds[i] +
                " | Name: " + patients[i]
            );
        }
    }

    static void searchPatient(int id) {
        for (int i = 0; i < count; i++) {
            if (patientIds[i] == id) {
                System.out.println("Patient found: " + patients[i]);
                return;
            }
        }

        System.out.println("Patient not found!");
    }

    static void dischargePatient(int id) {
        for (int i = 0; i < count; i++) {
            if (patientIds[i] == id) {

                for (int j = i; j < count - 1; j++) {
                    patients[j] = patients[j + 1];
                    patientIds[j] = patientIds[j + 1];
                }

                count--;
                System.out.println("Patient discharged successfully!");
                return;
            }
        }

        System.out.println("Patient not found!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT =====");
            System.out.println("1. Register Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Discharge Patient");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter patient name: ");
                    String name = sc.nextLine();

                    addPatient(name, id);
                    break;

                case 2:
                    viewPatients();
                    break;

                case 3:
                    System.out.print("Enter patient ID: ");
                    searchPatient(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter patient ID: ");
                    dischargePatient(sc.nextInt());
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

import java.util.Scanner;

public class TodoList {

    static String[] tasks = new String[5];
    static int count = 0;

    static void addTask(String task) {
        if (count < tasks.length) {
            tasks[count] = task;
            count++;
            System.out.println("Task added!");
        } else {
            System.out.println("Task list is full!");
        }
    }

    static void viewTasks() {
        if (count == 0) {
            System.out.println("No tasks available!");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + tasks[i]);
        }
    }

    static void deleteTask(int index) {
        if (index >= 1 && index <= count) {
            for (int i = index - 1; i < count - 1; i++) {
                tasks[i] = tasks[i + 1];
            }

            count--;
            System.out.println("Task deleted!");
        } else {
            System.out.println("Invalid task number!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== TO-DO LIST =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task: ");
                    addTask(sc.nextLine());
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    viewTasks();
                    System.out.print("Enter task number: ");
                    deleteTask(sc.nextInt());
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}

import java.util.Scanner;

public class TodoList {

    static String[] tasks = new String[5];
    static int count = 0;

    static void addTask(String task) {
        if (count < tasks.length) {
            tasks[count] = task;
            count++;
            System.out.println("Task added!");
        } else {
            System.out.println("Task list is full!");
        }
    }

    static void viewTasks() {
        if (count == 0) {
            System.out.println("No tasks available!");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + tasks[i]);
        }
    }

    static void deleteTask(int index) {
        if (index >= 1 && index <= count) {
            for (int i = index - 1; i < count - 1; i++) {
                tasks[i] = tasks[i + 1];
            }

            count--;
            System.out.println("Task deleted!");
        } else {
            System.out.println("Invalid task number!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== TO-DO LIST =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task: ");
                    addTask(sc.nextLine());
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    viewTasks();
                    System.out.print("Enter task number: ");
                    deleteTask(sc.nextInt());
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}


import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DigitalClock {

    public static void main(String[] args)
            throws InterruptedException {

        DateTimeFormatter format =
            DateTimeFormatter.ofPattern("hh:mm:ss a");

        while (true) {
            LocalTime time = LocalTime.now();

            System.out.print("\rCurrent Time: "
                    + time.format(format));

            Thread.sleep(1000);
        }
    }
}

import java.util.Scanner;

public class TodoList {

    static String[] tasks = new String[5];
    static int count = 0;

    static void addTask(String task) {
        if (count < tasks.length) {
            tasks[count] = task;
            count++;
            System.out.println("Task added!");
        } else {
            System.out.println("Task list is full!");
        }
    }

    static void viewTasks() {
        if (count == 0) {
            System.out.println("No tasks available!");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + tasks[i]);
        }
    }

    static void deleteTask(int index) {
        if (index >= 1 && index <= count) {
            for (int i = index - 1; i < count - 1; i++) {
                tasks[i] = tasks[i + 1];
            }

            count--;
            System.out.println("Task deleted!");
        } else {
            System.out.println("Invalid task number!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== TO-DO LIST =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task: ");
                    addTask(sc.nextLine());
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    viewTasks();
                    System.out.print("Enter task number: ");
                    deleteTask(sc.nextInt());
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
