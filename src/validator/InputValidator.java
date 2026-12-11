package validator;

import java.util.Scanner;

public class InputValidator {

    public static String readNonEmptyString(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("[Error] Input cannot be empty. Please try again.");
        }
    }

    public static int readIntInRange(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String raw = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(raw);
                if (value < min || value > max) {
                    System.out.printf("[Error] Please enter an integer between %d and %d.%n", min, max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("[Error] Invalid integer format. Please enter a valid number.");
            }
        }
    }

    public static double readMarks(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = sc.nextLine().trim().replace(',', '.');
            try {
                double marks = Double.parseDouble(raw);
                if (Double.isNaN(marks) || Double.isInfinite(marks) || marks < 0.0 || marks > 10.0) {
                    System.out.println("[Error] Marks must be in range [0.0, 10.0].");
                    continue;
                }
                return marks;
            } catch (NumberFormatException e) {
                System.out.println("[Error] Marks must be a valid number (e.g., 7.5).");
            }
        }
    }
}