package service;

import data.DataStore;
import model.Customer;
import model.Service;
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
                case "3":
                    System.out.println("Feature coming in next update...");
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
}
