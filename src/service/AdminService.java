package service;

import data.DataStore;
import model.Service;
import java.util.Iterator;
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
            switch (choice) {
                case "1":
                    addService(scanner);
                    break;
                case "2":
                    modifyService(scanner);
                    break;
                case "3":
                    removeService(scanner);
                    break;
                case "4":
                case "5":
                case "6":
                    System.out.println("Job tracking features coming in next update...");
                    break;
                case "0":
                    loggedIn = false;
                    System.out.println("Logged out of Admin portal.");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void addService(Scanner scanner) {
        System.out.print("Enter Service ID (e.g., S09): ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Service Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Charge (LKR): ");
        double charge = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Enter Estimated Days: ");
        int days = Integer.parseInt(scanner.nextLine().trim());

        DataStore.services.add(new Service(id, name, charge, days));
        System.out.println("Service added successfully.");
    }

    private void modifyService(Scanner scanner) {
        DataStore.services.forEach(System.out::println);
        System.out.print("Enter Service ID to modify: ");
        String id = scanner.nextLine().trim();

        for (Service s : DataStore.services) {
            if (s.getServiceId().equalsIgnoreCase(id)) {
                System.out.print("Enter New Name: ");
                s.setName(scanner.nextLine().trim());
                System.out.print("Enter New Charge (LKR): ");
                s.setCharge(Double.parseDouble(scanner.nextLine().trim()));
                System.out.print("Enter New Estimated Days: ");
                s.setEstimatedDays(Integer.parseInt(scanner.nextLine().trim()));
                System.out.println("Service updated successfully.");
                return;
            }
        }
        System.out.println("Service ID not found.");
    }

    private void removeService(Scanner scanner) {
        DataStore.services.forEach(System.out::println);
        System.out.print("Enter Service ID to remove: ");
        String id = scanner.nextLine().trim();

        Iterator<Service> iterator = DataStore.services.iterator();
        while (iterator.hasNext()) {
            Service s = iterator.next();
            if (s.getServiceId().equalsIgnoreCase(id)) {
                iterator.remove();
                System.out.println("Service removed successfully.");
                return;
            }
        }
        System.out.println("Service ID not found.");
    }
}
