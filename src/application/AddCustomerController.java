package application;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AddCustomerController {

    @FXML
    private TextField idField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField passField;

    @FXML
    private TextField addressField;

    @FXML
    private TextField contactField;

    @FXML
    private ComboBox<String> driverComboBox; // Add ComboBox to select driver

    private Connection connection;

    public void setConnection(Connection connection) {
        this.connection = connection;
        loadDrivers(); // Load drivers into the ComboBox
    }

    private void loadDrivers() {
        try {
            String query = "SELECT driver_id, driname FROM Driver";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String driverId = resultSet.getString("driver_id");
                String driverName = resultSet.getString("driname");
                driverComboBox.getItems().add(driverId + ": " + driverName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void addCustomer() {
        String id = idField.getText();
        String name = nameField.getText();
        String pass = passField.getText();
        String address = addressField.getText();
        String contact = contactField.getText();
        String selectedDriver = driverComboBox.getSelectionModel().getSelectedItem();

        if (id.isEmpty() || name.isEmpty() || pass.isEmpty() || address.isEmpty() || contact.isEmpty() || selectedDriver == null) {
            showAlert("Please fill in all fields and select a driver.");
            return;
        }

        try {
            int customerId = Integer.parseInt(id);

            // Retrieve driver_id based on the selected driver
            String[] parts = selectedDriver.split(":");
            int driverId = Integer.parseInt(parts[0]);

            // Insert customer into the database
            String query = "INSERT INTO Customerrs (customer_id, cusname, cuspass, cusaddress, cuscontact, driver_id) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, customerId);
            statement.setString(2, name);
            statement.setString(3, pass);
            statement.setString(4, address);
            statement.setString(5, contact);
            statement.setInt(6, driverId);

            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                showAlert("Customer added successfully!");
                clearFields();
            }
        } catch (NumberFormatException e) {
            showAlert("Please enter a valid customer ID.");
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error adding customer: " + e.getMessage());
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
        nameField.clear();
        passField.clear();
        addressField.clear();
        contactField.clear();
        driverComboBox.getSelectionModel().clearSelection();
    }
}
