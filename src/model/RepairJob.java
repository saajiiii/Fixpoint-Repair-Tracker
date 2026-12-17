package model;

import java.util.ArrayList;
import java.util.List;

public class RepairJob {
    private static int jobCounter = 1000;
    private int jobNumber;
    private String customerUsername;
    private String deviceName;
    private List<Service> selectedServices;
    private String status;

    public RepairJob(String customerUsername, String deviceName, List<Service> selectedServices) {
        this.jobNumber = ++jobCounter;
        this.customerUsername = customerUsername;
        this.deviceName = deviceName;
        this.selectedServices = new ArrayList<>(selectedServices);
        this.status = "Received";
    }

    public int getJobNumber() {
        return jobNumber;
    }

    public String getCustomerUsername() {
        return customerUsername;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public List<Service> getSelectedServices() {
        return selectedServices;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("Job #%d | Customer: %s | Device: %s | Status: %s",
                jobNumber, customerUsername, deviceName, status);
    }
}