package application;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddVehicleController {

    @FXML
    private TextField idField;

    @FXML
    private TextField makeField;

    @FXML
    private TextField modelField;

    @FXML
    private TextField plateField;

    private Connection connection;

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    @FXML
    private void addVehicle() {
        String id = idField.getText();
        String make = makeField.getText();
        String model = modelField.getText();
        String plate = plateField.getText();

        try {
            String query = "INSERT INTO Vehicle (vehicle_id, make, model, plate_number) VALUES (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, id);
            statement.setString(2, make);
            statement.setString(3, model);
            statement.setString(4, plate);

            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText(null);
                alert.setContentText("Vehicle added successfully!");
                alert.showAndWait();

                // Clear fields after successful insertion
                idField.clear();
                makeField.clear();
                modelField.clear();
                plateField.clear();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Error adding vehicle: " + e.getMessage());
            alert.showAndWait();
        }
    }
}
