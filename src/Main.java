import dsa.SortAndSearchDemo;
import model.Student;
import service.StudentManager;
import validator.InputValidator;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int initialCount = InputValidator.readIntInRange(sc, "Enter initial number of students (0 - 1000): ", 0, 1000);
        for (int i = 0; i < initialCount; i++) {
            System.out.printf("--- Student #%d ---%n", i + 1);
            inputAndAddStudent(sc, manager);
        }

        while (true) {
            printMenu();
            int choice = InputValidator.readIntInRange(sc, "Choose option: ", 0, 8);

            switch (choice) {
                case 1 -> inputAndAddStudent(sc, manager);
                case 2 -> displayList(manager.getAllSortedByRank(true), "ALL STUDENTS (SORTED BY MERGE SORT)");
                case 3 -> handleEdit(sc, manager);
                case 4 -> handleDelete(sc, manager);
                case 5 -> handleSortAndRank(sc, manager);
                case 6 -> handleSearch(sc, manager);
                case 7 -> handleBenchmark(sc);
                case 8 -> runRecursionDemo();
                case 0 -> {
                    System.out.println("Exiting program. Goodbye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("[Error] Invalid choice.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n================ STUDENT MANAGEMENT & DSA MENU ================");
        System.out.println("1. Add student");
        System.out.println("2. Display students & rank");
        System.out.println("3. Edit student by ID");
        System.out.println("4. Delete student by ID");
        System.out.println("5. Sort & Rank (Merge Sort / Insertion Sort / Max-Heap)");
        System.out.println("6. Search student by ID (Linear / Binary Search)");
        System.out.println("7. Measure execution time & memory (P7)");
        System.out.println("8. Recursion call-stack demo (P2)");
        System.out.println("0. Exit");
        System.out.println("===============================================================");
    }

    private static void inputAndAddStudent(Scanner sc, StudentManager manager) {
        while (true) {
            String id = InputValidator.readNonEmptyString(sc, "Enter ID: ");
            if (manager.findById(id) != null) {
                System.out.println("[Error] Duplicate ID. Please enter a unique ID.");
                continue;
            }
            String name = InputValidator.readNonEmptyString(sc, "Enter Name: ");
            double marks = InputValidator.readMarks(sc, "Enter Marks (0.0 - 10.0): ");
            Student s = new Student(id, name, marks);
            manager.addStudent(s);
            System.out.println("Added successfully: " + s);
            break;
        }
    }

    private static void handleEdit(Scanner sc, StudentManager manager) {
        if (manager.isEmpty()) {
            System.out.println("[Info] Student list is empty.");
            return;
        }
        String id = InputValidator.readNonEmptyString(sc, "Enter ID to edit: ");
        Student existing = manager.findById(id);
        if (existing == null) {
            System.out.println("[Error] Student ID not found.");
            return;
        }
        String newName = InputValidator.readNonEmptyString(sc, "Enter new Name: ");
        double newMarks = InputValidator.readMarks(sc, "Enter new Marks (0.0 - 10.0): ");
        manager.editStudent(id, newName, newMarks);
        System.out.println("Updated successfully: " + manager.findById(id));
    }

    private static void handleDelete(Scanner sc, StudentManager manager) {
        if (manager.isEmpty()) {
            System.out.println("[Info] Student list is empty.");
            return;
        }
        String id = InputValidator.readNonEmptyString(sc, "Enter ID to delete: ");
        if (manager.deleteStudent(id)) {
            System.out.println("Deleted student with ID: " + id);
        } else {
            System.out.println("[Error] Student ID not found.");
        }
    }

    private static void handleSortAndRank(Scanner sc, StudentManager manager) {
        if (manager.isEmpty()) {
            System.out.println("[Info] Student list is empty.");
            return;
        }
        System.out.println("1. Merge Sort | 2. Insertion Sort | 3. Max-Heap Ranking");
        int mode = InputValidator.readIntInRange(sc, "Select algorithm: ", 1, 3);
        List<Student> result = switch (mode) {
            case 1 -> manager.getAllSortedByRank(true);
            case 2 -> manager.getAllSortedByRank(false);
            default -> manager.getRankingUsingMaxHeap();
        };
        displayList(result, "RANKED STUDENT LIST");
    }

    private static void handleSearch(Scanner sc, StudentManager manager) {
        if (manager.isEmpty()) {
            System.out.println("[Info] Student list is empty.");
            return;
        }
        String id = InputValidator.readNonEmptyString(sc, "Enter ID to search: ");
        System.out.println("1. Linear Search O(n) | 2. Binary Search O(log n)");
        int mode = InputValidator.readIntInRange(sc, "Select search method: ", 1, 2);
        Student found = (mode == 1) ? manager.findById(id) : manager.binarySearchStudentById(id);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("[Info] Student not found.");
        }
    }

    private static void handleBenchmark(Scanner sc) {
        int n = InputValidator.readIntInRange(sc, "Enter n for benchmark (e.g., 1000, 10000, 50000): ", 10, 500_000);
        SortAndSearchDemo.benchmarkSort(n);
    }

    private static void runRecursionDemo() {
        int n = 5;
        System.out.printf("factorial(%d) = %d (each call pushes a stack frame until base case n <= 1)%n", n, factorial(n));
    }

    private static long factorial(int n) {
        if (n <= 1) {
            return 1L;
        }
        return n * factorial(n - 1);
    }

    private static void displayList(List<Student> list, String title) {
        System.out.println("\n--- " + title + " ---");
        if (list.isEmpty()) {
            System.out.println("[Info] No student records available.");
            return;
        }
        System.out.printf("%-10s | %-22s | %-5s | %-10s%n", "ID", "Name", "Marks", "Rank");
        System.out.println("-----------------------------------------------------------");
        int rankPos = 1;
        for (Student s : list) {
            System.out.printf("#%-2d %s%n", rankPos++, s);
        }
    }
}

