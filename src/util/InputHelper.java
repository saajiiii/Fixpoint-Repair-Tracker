package util;

import java.util.Scanner;

/**
 * Utility class providing safe, validated console input methods.
 * Prevents runtime crashes caused by non-numeric or empty user entries.
 */
public class InputHelper {

    /**
     * Prompts the user for a non-negative integer and loops until valid input is entered.
     *
     * @param scanner Active console Scanner instance
     * @param prompt  Message displayed to the user
     * @return Validated non-negative integer
     */
    public static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                if (val < 0) {
                    System.out.println("Error: Please enter a positive number.");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                // Catches alphabetic or special character inputs without crashing the program
                System.out.println("Error: Invalid number format. Please enter digits only.");
            }
        }
    }

    /**
     * Prompts the user for a non-negative decimal amount (used for service charges).
     *
     * @param scanner Active console Scanner instance
     * @param prompt  Message displayed to the user
     * @return Validated non-negative double value
     */
    public static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double val = Double.parseDouble(scanner.nextLine().trim());
                if (val < 0) {
                    System.out.println("Error: Amount cannot be negative.");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid numeric amount. Please try again.");
            }
        }
    }

    /**
     * Ensures the user enters a non-empty text string.
     *
     * @param scanner Active console Scanner instance
     * @param prompt  Message displayed to the user
     * @return Trimmed non-empty string
     */
    public static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Error: Input cannot be empty.");
        }
    }
}
