package model;

import java.util.ArrayList;
import java.util.List;

public class Booking {
    private String customerUsername;
    private List<RepairJob> jobs;
    private double totalBill;

    public Booking(String customerUsername) {
        this.customerUsername = customerUsername;
        this.jobs = new ArrayList<>();
    }

    public void addJob(RepairJob job) { jobs.add(job); }
    public List<RepairJob> getJobs() { return jobs; }
    public String getCustomerUsername() { return customerUsername; }
    public double getTotalBill() { return totalBill; }
    public void setTotalBill(double totalBill) { this.totalBill = totalBill; }
}