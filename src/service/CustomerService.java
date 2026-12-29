package service;

import data.DataStore;
import model.Booking;
import model.Customer;
import model.RepairJob;
import model.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CustomerService {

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

    private void bookRepair(Scanner scanner, Customer customer) {
        Booking booking = new Booking(customer.getUsername());
        boolean addingDevices = true;

        while (addingDevices) {
            System.out.print("\nEnter Device Name/Model (e.g., iPhone 13): ");
            String deviceName = scanner.nextLine().trim();
            if (deviceName.isEmpty()) {
                System.out.println("Device name cannot be empty.");
                continue;
            }

            List<Service> chosenServices = new ArrayList<>();
            boolean modifyingServices = true;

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
                        System.out.println("Please select at least one repair service before confirming.");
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
                        System.out.println("Service ID '" + id + "' not found.");
                    }
                } else if (input.toUpperCase().startsWith("REM ")) {
                    String id = input.substring(4).trim();
                    boolean removed = chosenServices.removeIf(s -> s.getServiceId().equalsIgnoreCase(id));
                    if (removed) {
                        System.out.println("Removed service ID: " + id.toUpperCase());
                    } else {
                        System.out.println("Service ID '" + id + "' was not in your selected list.");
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

        DataStore.allJobs.addAll(booking.getJobs());
        System.out.println("\nBooking confirmed!");
        for (RepairJob j : booking.getJobs()) {
            System.out.println("Generated: " + j);
        }
        calculateAndPrintBill(booking);
    }

    private void calculateAndPrintBill(Booking booking) {
        double serviceTotal = 0.0;
        int deviceCount = booking.getJobs().size();

        for (RepairJob job : booking.getJobs()) {
            for (Service s : job.getSelectedServices()) {
                serviceTotal += s.getCharge();
            }
        }

        double inspectionTotal = deviceCount * DataStore.INSPECTION_FEE;
        double grossTotal = serviceTotal + inspectionTotal;
        double discount = 0.0;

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

    private void checkJobStatus(Scanner scanner, Customer customer) {
        System.out.print("Enter your Repair Job Number: ");
        int jobNum = Integer.parseInt(scanner.nextLine().trim());

        for (RepairJob job : DataStore.allJobs) {
            if (job.getJobNumber() == jobNum && job.getCustomerUsername().equals(customer.getUsername())) {
                System.out.println("Job Status: " + job);
                return;
            }
        }
        System.out.println("No job found under your account with Job Number #" + jobNum);
    }

    private Service findServiceById(String id) {
        for (Service s : DataStore.services) {
            if (s.getServiceId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }
}
