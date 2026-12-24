package data;

import java.util.List;
import model.RepairJob;
import java.util.HashMap;
import model.Service;
import java.util.ArrayList;
import model.Customer;
import java.util.Map;

public class DataStore {
    public static final double INSPECTION_FEE = 700.0; // LKR 500 + (4 * 50)
    public static List<Service> services = new ArrayList<>();
    public static Map<String, Customer> customers = new HashMap<>();
    public static List<RepairJob> allJobs = new ArrayList<>();

    static {
        // 8 Pre-loaded Repair Services
        services.add(new Service("S01", "Screen Replacement", 15000.0, 2));
        services.add(new Service("S05", "Camera Lens Replacement", 5500.0, 2));
        services.add(new Service("S06", "Speaker / Mic Repair", 3500.0, 1));
        services.add(new Service("S07", "Water Damage Diagnostics", 4000.0, 3));
        services.add(new Service("S02", "Battery Replacement", 6500.0, 1));
        services.add(new Service("S03", "Charging Port Repair", 4500.0, 1));
        services.add(new Service("S04", "Software Reinstallation", 2500.0, 1));
        services.add(new Service("S08", "Back Glass Replacement", 8000.0, 2));

        // 3 Sample Customers
        customers.put("john", new Customer("john", "pass123", "John Perera"));
        customers.put("Jane", new Customer("Jane", "pass123", "Jane Silva"));
        customers.put("kasun", new Customer("kasun", "pass123", "Kasun Fernando"));
    }
}
