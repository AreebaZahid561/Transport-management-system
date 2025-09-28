package application;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class CustomerInfo {
    private final StringProperty driverName;
    private final StringProperty driverContact;
    private final StringProperty vehicleModel;
    private final StringProperty plateNumber;

    public CustomerInfo(String driverName, String driverContact, String vehicleModel, String plateNumber) {
        this.driverName = new SimpleStringProperty(driverName);
        this.driverContact = new SimpleStringProperty(driverContact);
        this.vehicleModel = new SimpleStringProperty(vehicleModel);
        this.plateNumber = new SimpleStringProperty(plateNumber);
    }

    public String getDriverName() {
        return driverName.get();
    }

    public StringProperty driverNameProperty() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName.set(driverName);
    }

    public String getDriverContact() {
        return driverContact.get();
    }

    public StringProperty driverContactProperty() {
        return driverContact;
    }

    public void setDriverContact(String driverContact) {
        this.driverContact.set(driverContact);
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
