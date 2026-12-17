package model;

public class Service {private String serviceId;
    private String name;
    private double charge;
    private int estimatedDays;

    public Service(String serviceId, String name, double charge, int estimatedDays) {
        this.serviceId = serviceId;
        this.name = name;
        this.charge = charge;
        this.estimatedDays = estimatedDays;
    }

    public String getServiceId() { return serviceId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getCharge() { return charge; }
    public void setCharge(double charge) { this.charge = charge; }
    public int getEstimatedDays() { return estimatedDays; }
    public void setEstimatedDays(int estimatedDays) { this.estimatedDays = estimatedDays; }

    @Override
    public String toString() {
        return String.format("[%s] %s - LKR %.2f (%d days)", serviceId, name, charge, estimatedDays);
    }
}
}
