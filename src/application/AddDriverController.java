package application;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AddDriverController {

    @FXML
    private TextField idField;
    @FXML
    private TextField pasField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField contactField;

    @FXML
    private TextField licenseField;

    @FXML
    private ComboBox<String> vehicleComboBox;

    private Connection connection;

    public void setConnection(Connection connection) {
        this.connection = connection;
        loadVehicles();
    }

    private void loadVehicles() {
        try {
            String query = "SELECT vehicle_id, make, model FROM Vehicle";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                int vehicleId = resultSet.getInt("vehicle_id");
                String make = resultSet.getString("make");
                String model = resultSet.getString("model");
                vehicleComboBox.getItems().add(vehicleId + " - " + make + " " + model);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void addDriver() {
        String id = idField.getText();
        String name = nameField.getText();
        String pass = pasField.getText();
        String contact = contactField.getText();
        String license = licenseField.getText();
        String selectedVehicle = vehicleComboBox.getSelectionModel().getSelectedItem();

        if (id.isEmpty() || name.isEmpty() || contact.isEmpty() || license.isEmpty() || selectedVehicle == null || selectedVehicle.isEmpty()) {
            showAlert("Please fill in all fields.");
            return;
        }

        try {
            int driverId = Integer.parseInt(id);

            // Extract vehicle_id from the selected item
            String vehicleIdStr = selectedVehicle.split(" - ")[0];
            int vehicleId = Integer.parseInt(vehicleIdStr);

            // Insert driver into the database
            String query = "INSERT INTO Driver (driver_id, dripass, driname, dricontact, licenseNo, vehicle_id) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, driverId);
            statement.setString(2, pass);
            statement.setString(3, name);
            statement.setString(4, contact);
            statement.setString(5, license);
            statement.setInt(6, vehicleId);

            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                showAlert("Driver added successfully!");
                clearFields();
            }
        } catch (NumberFormatException e) {
            showAlert("Please enter a valid driver ID.");
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error adding driver: " + e.getMessage());
        }
    }


    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearFields() {
        idField.clear();
        pasField.clear();
        nameField.clear();
        contactField.clear();
        licenseField.clear();
        vehicleComboBox.getSelectionModel().clearSelection();
    }
}
