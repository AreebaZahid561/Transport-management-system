package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableView;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.control.TableColumn;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.collections.FXCollections;
import javafx.beans.property.SimpleStringProperty;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class AdminController {

    @FXML
    private TabPane tabPane;

    @FXML
    private TableView<ObservableList<String>> customerTableView;

    @FXML
    private TableView<ObservableList<String>> driverTableView;

    @FXML
    private TableView<ObservableList<String>> vehicleTableView;

    private Connection connection;

    @FXML
    public void initialize() {
        try {
            connection = DatabaseConnection.getConnection();
            tabPane.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> {
                if (newTab != null) {
                    switch (newTab.getText()) {
                        case "Customers":
                            populateCustomerTable();
                            break;
                        case "Drivers":
                            populateDriverTable();
                            break;
                        case "Vehicles":
                            populateVehicleTable();
                            break;
                        default:
                            break;
                    }
                }
            });
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void handleCustomersButtonAction() {
        tabPane.getSelectionModel().select(0); // Select "Customers" tab
        populateCustomerTable(); // Populate customer table
    }

    @FXML
    private void handleDriversButtonAction() {
        tabPane.getSelectionModel().select(1); // Select "Drivers" tab
        populateDriverTable(); // Populate driver table
    }

    @FXML
    private void handleVehiclesButtonAction() {
        tabPane.getSelectionModel().select(2); // Select "Vehicles" tab
        populateVehicleTable(); // Populate vehicle table
    }

    @FXML
    private void handleAddCustomerButtonAction() {
        openAddWindow("Add Customer", "addCustomer.fxml");
    }

    @FXML
    private void handleAddDriverButtonAction() {
        openAddWindow("Add Driver", "addDriver.fxml");
    }

    @FXML
    private void handleAddVehicleButtonAction() {
        openAddWindow("Add Vehicle", "addVehicle.fxml");
    }
    @FXML
    private void handleupdateCustomerButtonAction() {
        openupdateWindow("update Customer", "UpdateCustomer.fxml");
    }
    @FXML
    private void handleupdateDriverButtonAction() {
        openupdateWindow("update driver", "UpdateDriver.fxml");
    }
    @FXML
    private void handleupdateVehicleButtonAction() {
        openupdateWindow("update vehicle", "UpdateVehicle.fxml");
    }



    @FXML
    private void handleDeleteCustomerButtonAction(ActionEvent event) {
        deleteRecord("Customerrs", "customer_id", customerTableView);
    }

    @FXML
    private void handleDeleteDriverButtonAction(ActionEvent event) {
        deleteRecord("Driver", "driver_id", driverTableView);
    }

    @FXML
    private void handleDeleteVehicleButtonAction(ActionEvent event) {
        deleteRecord("Vehicle", "vehicle_id", vehicleTableView);
    }
    @FXML
    private void handleLogoutButtonAction(ActionEvent event) {
        openMainPage();
    }

    private void openMainPage() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Sample.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Login Page");
            stage.setScene(new Scene(root));
            stage.show();

            // Close the current window
            Stage currentStage = (Stage) tabPane.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    
    private void deleteRecord(String tableName, String idColumn, TableView<ObservableList<String>> tableView) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("deleteRecord.fxml"));
            Parent root = loader.load();

            DeleteRecordController controller = loader.getController();
            controller.setParameters(connection, tableName, idColumn, this, tableView);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Delete " + tableName);
            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void openAddWindow(String title, String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(title);

            if (fxmlFile.equals("addCustomer.fxml")) {
                AddCustomerController controller = loader.getController();
                controller.setConnection(connection);
            } else if (fxmlFile.equals("addDriver.fxml")) {
                AddDriverController controller = loader.getController();
                controller.setConnection(connection);
            } else if (fxmlFile.equals("addVehicle.fxml")) {
                AddVehicleController controller = loader.getController();
                controller.setConnection(connection);
            }

            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void openupdateWindow(String title, String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(title);

            if (fxmlFile.equals("UpdateCustomer.fxml")) {
                UpdateCustomerController controller = loader.getController();
                controller.setConnection(connection);
            } else if (fxmlFile.equals("UpdateDriver.fxml")) {
            	 UpdateDriverController controller = loader.getController();
                controller.setConnection(connection);
            } else if (fxmlFile.equals("UpdateVehicle.fxml")) {
            	 UpdateVehicleController controller = loader.getController();
                controller.setConnection(connection);
            }

            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void populateCustomerTable() {
        String query = "SELECT customer_id,cusname, cusaddress, cuscontact FROM Customerrs";
        populateTable(query, customerTableView);
    }

    private void populateDriverTable() {
        String query = "SELECT  driver_id,driname, dricontact, licenseNo FROM Driver";
        populateTable(query, driverTableView);
    }

    private void populateVehicleTable() {
        String query = "SELECT vehicle_id,make, model, plate_number FROM Vehicle";
        populateTable(query, vehicleTableView);
    }

    public void populateTable(String query, TableView<ObservableList<String>> tableView) {
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();
            ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();

            tableView.getColumns().clear();

            for (int i = 0; i < resultSet.getMetaData().getColumnCount(); i++) {
                final int index = i;
                TableColumn<ObservableList<String>, String> column = new TableColumn<>(resultSet.getMetaData().getColumnName(i + 1));
                column.setCellValueFactory(cellData -> {
                    ObservableList<String> row = cellData.getValue();
                    if (row != null && row.size() > index) {
                        return new SimpleStringProperty(row.get(index));
                    } else {
                        return new SimpleStringProperty("");
                    }
                });
                tableView.getColumns().add(column);
            }

            while (resultSet.next()) {
                ObservableList<String> row = FXCollections.observableArrayList();
                for (int i = 1; i <= resultSet.getMetaData().getColumnCount(); i++) {
                    row.add(resultSet.getString(i));
                }
                data.add(row);
            }

            tableView.setItems(data);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void populateTable(TableView<ObservableList<String>> tableView) {
        if (tableView.equals(customerTableView)) {
            populateCustomerTable();
        } else if (tableView.equals(driverTableView)) {
            populateDriverTable();
        } else if (tableView.equals(vehicleTableView)) {
            populateVehicleTable();
        }
    }
}