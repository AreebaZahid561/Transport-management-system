package application;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DeleteRecordController {

    @FXML
    private Label titleLabel;

    @FXML
    private TextField idField;

    @FXML
    private Button deleteButton;

    @FXML
    private Button cancelButton;

    private Connection connection;
    private String tableName;
    private String idColumn;
    private AdminController adminController;
    private TableView<ObservableList<String>> tableView;

    public void setParameters(Connection connection, String tableName, String idColumn, AdminController adminController, TableView<ObservableList<String>> tableView) {
        this.connection = connection;
        this.tableName = tableName;
        this.idColumn = idColumn;
        this.adminController = adminController;
        this.tableView = tableView;
        titleLabel.setText("Delete " + tableName);
    }

    @FXML
    private void handleDeleteButtonAction() {
        String id = idField.getText();
        if (id != null && !id.isEmpty()) {
            String query = "SELECT driver_id FROM Driver WHERE vehicle_id = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setInt(1, Integer.parseInt(id));
                ResultSet resultSet = statement.executeQuery();
                if (resultSet.next()) {
                    // Vehicle is assigned to a driver, cannot be deleted
                    Alert alert = new Alert(Alert.AlertType.WARNING);
                    alert.setTitle("Warning");
                    alert.setHeaderText(null);
                    alert.setContentText("This vehicle is currently assigned to a driver and cannot be deleted.");
                    alert.showAndWait();
                } else {
                    // Vehicle is not assigned to any driver, proceed with deletion
                    deleteVehicle(id);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            // ID field is empty
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning");
            alert.setHeaderText(null);
            alert.setContentText("Please enter the ID of the vehicle to delete.");
            alert.showAndWait();
        }
    }

    private void deleteVehicle(String id) {
        String deleteQuery = "DELETE FROM Vehicle WHERE vehicle_id = ?";
        try (PreparedStatement deleteStatement = connection.prepareStatement(deleteQuery)) {
            deleteStatement.setInt(1, Integer.parseInt(id));
            int rowsAffected = deleteStatement.executeUpdate();
            if (rowsAffected > 0) {
                Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                successAlert.setTitle("Success");
                successAlert.setHeaderText(null);
                successAlert.setContentText("Vehicle deleted successfully!");
                successAlert.showAndWait();
                adminController.populateTable(tableView);
                closeWindow();
            } else {
                // No vehicle found with the given ID
                Alert failureAlert = new Alert(Alert.AlertType.WARNING);
                failureAlert.setTitle("Failure");
                failureAlert.setHeaderText(null);
                failureAlert.setContentText("Vehicle not found!");
                failureAlert.showAndWait();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void handleCancelButtonAction() {
        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }
}
