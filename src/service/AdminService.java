package service;

import data.DataStore;
import model.RepairJob;
import model.Service;
import util.InputHelper;
import java.util.Iterator;
import java.util.Scanner;

/**
 * Handles administrator authentication, repair service management,
 * and repair job tracking operations for FixPoint Mobile Care.
 */
public class AdminService {
    // Hardcoded administrator credentials for console authentication
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "admin123";

    /**
     * Authenticates the administrator before granting access to the admin menu.
     *
     * @param scanner Active console Scanner instance
     * @return true if credentials match, false otherwise
     */
    public boolean login(Scanner scanner) {
        System.out.print("Enter Admin Username: ");
        String user = scanner.nextLine().trim();
        System.out.print("Enter Admin Password: ");
        String pass = scanner.nextLine().trim();

        if (ADMIN_USER.equals(user) && ADMIN_PASS.equals(pass)) {
            System.out.println("Admin login successful!");
            return true;
        }
        System.out.println("Error: Invalid admin credentials.");
        return false;
    }

    /**
     * Displays the interactive administrator control menu.
     *
     * @param scanner Active console Scanner instance
     */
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
                    viewAllJobs();
                    break;
                case "5":
                    updateJobStatus(scanner);
                    break;
                case "6":
                    searchJobByNumber(scanner);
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

    /**
     * Adds a new repair service after checking for duplicate service IDs.
     */
    private void addService(Scanner scanner) {
        String id = InputHelper.readNonEmptyString(scanner, "Enter Service ID (e.g., S09): ");
        for (Service s : DataStore.services) {
            if (s.getServiceId().equalsIgnoreCase(id)) {
                System.out.println("Error: Service ID '" + id + "' already exists.");
                return;
            }
        }
        String name = InputHelper.readNonEmptyString(scanner, "Enter Service Name: ");
        double charge = InputHelper.readDouble(scanner, "Enter Charge (LKR): ");
        int days = InputHelper.readInt(scanner, "Enter Estimated Days: ");

        DataStore.services.add(new Service(id.toUpperCase(), name, charge, days));
        System.out.println("Service added successfully.");
    }

    /**
     * Modifies the name, charge, and estimated completion days of an existing service.
     */
    private void modifyService(Scanner scanner) {
        DataStore.services.forEach(System.out::println);
        String id = InputHelper.readNonEmptyString(scanner, "Enter Service ID to modify: ");

        for (Service s : DataStore.services) {
            if (s.getServiceId().equalsIgnoreCase(id)) {
                s.setName(InputHelper.readNonEmptyString(scanner, "Enter New Name: "));
                s.setCharge(InputHelper.readDouble(scanner, "Enter New Charge (LKR): "));
                s.setEstimatedDays(InputHelper.readInt(scanner, "Enter New Estimated Days: "));
                System.out.println("Service updated successfully.");
                return;
            }
        }
        System.out.println("Error: Service ID not found.");
    }

    /**
     * Safely removes a service from the list using an Iterator to avoid
     * ConcurrentModificationException during list traversal.
     */
    private void removeService(Scanner scanner) {
        DataStore.services.forEach(System.out::println);
        String id = InputHelper.readNonEmptyString(scanner, "Enter Service ID to remove: ");

        Iterator<Service> iterator = DataStore.services.iterator();
        while (iterator.hasNext()) {
            Service s = iterator.next();
            if (s.getServiceId().equalsIgnoreCase(id)) {
                iterator.remove(); // Safe removal while iterating
                System.out.println("Service removed successfully.");
                return;
            }
        }
        System.out.println("Error: Service ID not found.");
    }

    /**
     * Displays all customer repair jobs currently stored in memory.
     */
    private void viewAllJobs() {
        if (DataStore.allJobs.isEmpty()) {
            System.out.println("No repair jobs recorded yet.");
            return;
        }
        System.out.println("\n ALL REPAIR JOBS ");
        for (RepairJob job : DataStore.allJobs) {
            System.out.println(job);
        }
    }

    /**
     * Updates the lifecycle status of a specific repair job by its job number.
     */
    private void updateJobStatus(Scanner scanner) {
        if (DataStore.allJobs.isEmpty()) {
            System.out.println("No repair jobs available to update.");
            return;
        }
        viewAllJobs();
        int jobNum = InputHelper.readInt(scanner, "Enter Job Number to update: ");

        for (RepairJob job : DataStore.allJobs) {
            if (job.getJobNumber() == jobNum) {
                System.out.println("Statuses: 1. Received | 2. In Progress | 3. Ready for Collection | 4. Collected");
                System.out.print("Select new status number: ");
                String opt = scanner.nextLine().trim();
                switch (opt) {
                    case "1": job.setStatus("Received"); break;
                    case "2": job.setStatus("In Progress"); break;
                    case "3": job.setStatus("Ready for Collection"); break;
                    case "4": job.setStatus("Collected"); break;
                    default:
                        System.out.println("Error: Invalid status choice.");
                        return;
                }
                System.out.println("Status updated to: " + job.getStatus());
                return;
            }
        }
        System.out.println("Error: Job number not found.");
    }

    /**
     * Searches for and displays a repair job matching the given job number.
     */
    private void searchJobByNumber(Scanner scanner) {
        int jobNum = InputHelper.readInt(scanner, "Enter Job Number to search: ");

        for (RepairJob job : DataStore.allJobs) {
            if (job.getJobNumber() == jobNum) {
                System.out.println("Found: " + job);
                return;
            }
        }
        System.out.println("No job found with number #" + jobNum);
    }
}
