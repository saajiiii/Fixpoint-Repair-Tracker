package service;

import data.DataStore;
import model.Booking;
import model.Customer;
import model.RepairJob;
import model.Service;
import util.InputHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Handles customer authentication, service browsing, multi-device repair bookings,
 * bill calculation with conditional discounts, and job status tracking.
 */
public class CustomerService {

    /**
     * Validates customer login credentials against pre-loaded customer accounts.
     *
     * @param scanner Active console Scanner instance
     * @return Authenticated Customer object, or null if login fails
     */
    public Customer login(Scanner scanner) {
        System.out.print("Enter Customer Username: ");
        String user = scanner.nextLine().trim();
        System.out.print("Enter Password: ");
        String pass = scanner.nextLine().trim();

        if (user.isEmpty() || pass.isEmpty()) {
            System.out.println("Error: Username and password cannot be empty.");
            return null;
        }

        Customer customer = DataStore.customers.get(user);
        if (customer != null && customer.getPassword().equals(pass)) {
            System.out.println("Welcome, " + customer.getFullName() + "!");
            return customer;
        }

        System.out.println("Error: Invalid customer username or password.");
        return null;
    }

    /**
     * Displays the customer portal menu and routes selected actions.
     */
    public void showCustomerMenu(Scanner scanner, Customer customer) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n CUSTOMER MENU (" + customer.getFullName() + ") ");
            System.out.println("1. View Available Repair Services");
            System.out.println("2. Book a Repair Job");
            System.out.println("3. Check Repair Job Status");
            System.out.println("0. Logout");
            System.out.print("Select option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    listServices();
                    break;
                case "2":
                    bookRepair(scanner, customer);
                    break;
                case "3":
                    checkJobStatus(scanner, customer);
                    break;
                case "0":
                    loggedIn = false;
                    System.out.println("Logged out of Customer portal.");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    /**
     * Prints all available repair services along with charges and estimated repair days.
     */
    public void listServices() {
        System.out.println("\n AVAILABLE REPAIR SERVICES ");
        if (DataStore.services.isEmpty()) {
            System.out.println("No repair services currently available.");
            return;
        }
        for (Service s : DataStore.services) {
            System.out.println(s);
        }
    }

    /**
     * Allows a customer to book repairs for one or more devices, adding or removing
     * services dynamically before confirming the final booking.
     */
    private void bookRepair(Scanner scanner, Customer customer) {
        Booking booking = new Booking(customer.getUsername());
        boolean addingDevices = true;

        while (addingDevices) {
            String deviceName = InputHelper.readNonEmptyString(scanner, "\nEnter Device Name/Model (e.g., iPhone 13): ");

            List<Service> chosenServices = new ArrayList<>();
            boolean modifyingServices = true;

            // Loop allowing customer to add/remove services before locking in the device
            while (modifyingServices) {
                listServices();
                System.out.println("\nSelected services for " + deviceName + ":");
                if (chosenServices.isEmpty()) {
                    System.out.println("  (None yet)");
                } else {
                    for (Service cs : chosenServices) {
                        System.out.println("  - " + cs);
                    }
                }

                System.out.println("Commands: [ADD <ID>] to add | [REM <ID>] to remove | [DONE] to confirm device");
                System.out.print("Enter command: ");
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("DONE")) {
                    if (chosenServices.isEmpty()) {
                        System.out.println("Error: Please select at least one repair service before confirming.");
                    } else {
                        modifyingServices = false;
                    }
                } else if (input.toUpperCase().startsWith("ADD ")) {
                    String id = input.substring(4).trim();
                    Service found = findServiceById(id);
                    if (found != null) {
                        chosenServices.add(found);
                        System.out.println("Added: " + found.getName());
                    } else {
                        System.out.println("Error: Service ID '" + id + "' not found.");
                    }
                } else if (input.toUpperCase().startsWith("REM ")) {
                    String id = input.substring(4).trim();
                    boolean removed = chosenServices.removeIf(s -> s.getServiceId().equalsIgnoreCase(id));
                    if (removed) {
                        System.out.println("Removed service ID: " + id.toUpperCase());
                    } else {
                        System.out.println("Error: Service ID '" + id + "' was not in your selected list.");
                    }
                } else {
                    System.out.println("Invalid command. Example: ADD S01, REM S01, or DONE.");
                }
            }

            RepairJob job = new RepairJob(customer.getUsername(), deviceName, chosenServices);
            booking.addJob(job);

            System.out.print("Add another device to this booking? (yes/no): ");
            if (!scanner.nextLine().trim().equalsIgnoreCase("yes")) {
                addingDevices = false;
            }
        }

        // Persist confirmed jobs to global memory and print itemized receipt
        DataStore.allJobs.addAll(booking.getJobs());
        System.out.println("\nBooking confirmed!");
        for (RepairJob j : booking.getJobs()) {
            System.out.println("Generated: " + j);
        }
        calculateAndPrintBill(booking);
    }

    /**
     * Calculates the total repair bill including LKR 700 inspection fee per device
     * and applies a 10% discount strictly when the gross total exceeds LKR 25,000.
     *
     * @param booking Confirmed Booking containing one or more repair jobs
     */
    private void calculateAndPrintBill(Booking booking) {
        double serviceTotal = 0.0;
        int deviceCount = booking.getJobs().size();

        // Sum all selected service charges across every booked device
        for (RepairJob job : booking.getJobs()) {
            for (Service s : job.getSelectedServices()) {
                serviceTotal += s.getCharge();
            }
        }

        // Add personalised inspection fee (LKR 700 per device for Student ID ending in 4)
        double inspectionTotal = deviceCount * DataStore.INSPECTION_FEE;
        double grossTotal = serviceTotal + inspectionTotal;
        double discount = 0.0;

        // Discount applies ONLY when grossTotal is strictly above LKR 25,000
        if (grossTotal > 25000.0) {
            discount = grossTotal * 0.10;
        }

        double finalBill = grossTotal - discount;
        booking.setTotalBill(finalBill);

        System.out.println("\n REPAIR BILL RECEIPT ");
        System.out.printf("Devices Booked: %d\n", deviceCount);
        System.out.printf("Total Service Charges: LKR %.2f\n", serviceTotal);
        System.out.printf("Inspection Fees (LKR 700.00/device): LKR %.2f\n", inspectionTotal);
        System.out.printf("Gross Total: LKR %.2f\n", grossTotal);
        if (discount > 0) {
            System.out.printf("Discount (10%% applied): -LKR %.2f\n", discount);
        }
        System.out.printf("FINAL PAYABLE BILL: LKR %.2f\n", finalBill);
        System.out.println("===========================");
    }

    /**
     * Allows a customer to check the status of their own repair job by job number.
     */
    private void checkJobStatus(Scanner scanner, Customer customer) {
        int jobNum = InputHelper.readInt(scanner, "Enter your Repair Job Number: ");

        for (RepairJob job : DataStore.allJobs) {
            // Ensure customers can only view jobs belonging to their own account
            if (job.getJobNumber() == jobNum && job.getCustomerUsername().equals(customer.getUsername())) {
                System.out.println("Job Status: " + job);
                return;
            }
        }
        System.out.println("No job found under your account with Job Number #" + jobNum);
    }

    /**
     * Helper method to locate a Service object by its unique service ID.
     */
    private Service findServiceById(String id) {
        for (Service s : DataStore.services) {
            if (s.getServiceId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }
}
