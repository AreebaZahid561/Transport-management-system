package application;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateVehicleController {

    @FXML
    private TextField idField;

    @FXML
    private TextField makeField;

    @FXML
    private TextField modelField;

    @FXML
    private TextField plateNumberField;

    private Connection connection;

    // Set the connection object
    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    @FXML
    private void updateVehicle() {
        // Check if connection is null before proceeding
        if (connection == null) {
            System.err.println("Connection is null. Please set the connection before updating.");
            return;
        }

        String id = idField.getText();
        String make = makeField.getText();
        String model = modelField.getText();
        String plateNumber = plateNumberField.getText();

        try {
            String query = "UPDATE Vehicle SET make=?, model=?, plate_number=? WHERE vehicle_id=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, make);
            statement.setString(2, model);
            statement.setString(3, plateNumber);
            statement.setString(4, id);

            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated > 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText(null);
                alert.setContentText("Vehicle updated successfully!");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Failed to update vehicle!");
                alert.showAndWait();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
