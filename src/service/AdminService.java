package service;

import java.util.Scanner;

public class AdminService {
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "admin123";

    public boolean login(Scanner scanner) {
        System.out.print("Enter Admin Username: ");
        String user = scanner.nextLine().trim();
        System.out.print("Enter Admin Password: ");
        String pass = scanner.nextLine().trim();

        if (ADMIN_USER.equals(user) && ADMIN_PASS.equals(pass)) {
            System.out.println("Admin login successful!");
            return true;
        }
        System.out.println("Invalid admin credentials.");
        return false;
    }

    public void showAdminMenu(Scanner scanner) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n ADMIN MENU ");
            System.out.println("1. Add Repair Service");
            System.out.println("2. Modify Repair Service");
            System.out.println("3. Remove Repair Service");
            System.out.println("4. View All Repair Jobs");
            System.out.println("5. Update Job Status");
            System.out.println("6. Search Job by Job Number");
            System.out.println("0. Logout");
            System.out.print("Select option: ");

            String choice = scanner.nextLine().trim();
            if ("0".equals(choice)) {
                loggedIn = false;
                System.out.println("Logged out of Admin portal.");
            } else {
                System.out.println("Feature coming in next update...");
            }
        }
    }
}
