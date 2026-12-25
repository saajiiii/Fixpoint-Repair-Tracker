import service.AdminService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AdminService adminService = new AdminService();
        boolean running = true;

        while (running) {
            System.out.println("\n FIXPOINT MOBILE CARE ");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    if (adminService.login(scanner)) {
                        adminService.showAdminMenu(scanner);
                    }
                    break;
                case "2":
                    System.out.println("Customer portal coming soon...");
                    break;
                case "0":
                    running = false;
                    System.out.println("System shutting down.");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}
