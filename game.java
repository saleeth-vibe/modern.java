import java.util.Scanner;

public class LibraryManagement {

    static String[] books = new String[5];
    static int count = 0;

    static void addBook(String book) {
        if (count < books.length) {
            books[count] = book;
            count++;
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full!");
        }
    }

    static void viewBooks() {
        if (count == 0) {
            System.out.println("No books available!");
            return;
        }

        System.out.println("\n===== BOOK LIST =====");

        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + books[i]);
        }
    }

    static void searchBook(String name) {
        for (int i = 0; i < count; i++) {
            if (books[i].equalsIgnoreCase(name)) {
                System.out.println("Book found: " + books[i]);
                return;
            }
        }

        System.out.println("Book not found!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter book name: ");
                    String book = sc.nextLine();
                    addBook(book);
                    break;

                case 2:
                    viewBooks();
                    break;

                case 3:
                    System.out.print("Enter book to search: ");
                    String name = sc.nextLine();
                    searchBook(name);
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
