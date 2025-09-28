package application;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class DriverInfo {
    private final StringProperty customerName;
    private final StringProperty customerContact;
    private final StringProperty vehicleModel;
    private final StringProperty plateNumber;

    public DriverInfo(String customerName, String customerContact, String vehicleModel, String plateNumber) {
        this.customerName = new SimpleStringProperty(customerName);
        this.customerContact = new SimpleStringProperty(customerContact);
        this.vehicleModel = new SimpleStringProperty(vehicleModel);
        this.plateNumber = new SimpleStringProperty(plateNumber);
    }

    public String getCustomerName() {
        return customerName.get();
    }

    public StringProperty customerNameProperty() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName.set(customerName);
    }

    public String getCustomerContact() {
        return customerContact.get();
    }

    public StringProperty customerContactProperty() {
        return customerContact;
    }

    public void setCustomerContact(String customerContact) {
        this.customerContact.set(customerContact);
    }

    public String getVehicleModel() {
        return vehicleModel.get();
    }

    public StringProperty vehicleModelProperty() {
        return vehicleModel;
    }

    public void setVehicleModel(String vehicleModel) {
        this.vehicleModel.set(vehicleModel);
    }

    public String getPlateNumber() {
        return plateNumber.get();
    }

    public StringProperty plateNumberProperty() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber.set(plateNumber);
    }
}
