package application;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateCustomerController {

    @FXML
    private TextField idField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField addressField;

    @FXML
    private TextField contactField;

    private Connection connection;

    // Set the connection object
    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    @FXML
    private void updateCustomer() {
        // Check if connection is null before proceeding
        if (connection == null) {
            System.err.println("Connection is null. Please set the connection before updating.");
            return;
        }

        String id = idField.getText();
        String name = nameField.getText();
        String address = addressField.getText();
        String contact = contactField.getText();

        try {
            String query = "UPDATE Customerrs SET cusname=?, cusaddress=?, cuscontact=? WHERE customer_id=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, name);
            statement.setString(2, address);
            statement.setString(3, contact);
            statement.setString(4, id);

            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated > 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText(null);
                alert.setContentText("Customer updated successfully!");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Failed to update customer!");
                alert.showAndWait();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
