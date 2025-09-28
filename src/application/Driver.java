package application;

public class Driver {
    private int driverId;
    private int vehicleId;
    private int orderId;
    private int customerId;
    private String name;
    private String contact;
    private String licenseNo;

    public Driver(int driverId, int vehicleId, int orderId, int customerId, String name, String contact, String licenseNo) {
        this.driverId = driverId;
        this.vehicleId = vehicleId;
        this.orderId = orderId;
        this.customerId = customerId;
        this.name = name;
        this.contact = contact;
        this.licenseNo = licenseNo;
    }

    // Getters and setters
}
