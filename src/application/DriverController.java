package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;

public class DriverController {

    @FXML
    private TableView<DriverInfo> driverTableView;

    @FXML
    private TableColumn<DriverInfo, String> customerNameColumn;

    @FXML
    private TableColumn<DriverInfo, String> customerContactColumn;

    @FXML
    private TableColumn<DriverInfo, String> vehicleModelColumn;

    @FXML
    private TableColumn<DriverInfo, String> plateNumberColumn;

    @FXML
    private AnchorPane rootPane;

    @FXML
    private Button logoutButton;

    private Connection connection;
    private int userId;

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

            Stage currentStage = (Stage) rootPane.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void initialize() {
        connection = Main.getConnection();
    }

    public void setUserId(int userId) {
        this.userId = userId;
        loadDriverData();
    }

    private void loadDriverData() {
        ObservableList<DriverInfo> driverData = FXCollections.observableArrayList();
        String query = "SELECT * FROM Driver_View WHERE driver_id = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String customerName = resultSet.getString("customer_name");
                String customerContact = resultSet.getString("customer_contact");
                String vehicleModel = resultSet.getString("vehicle_model");
                String plateNumber = resultSet.getString("vehicle_plate_number");

                driverData.add(new DriverInfo(customerName, customerContact, vehicleModel, plateNumber));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        customerNameColumn.setCellValueFactory(cellData -> cellData.getValue().customerNameProperty());
        customerContactColumn.setCellValueFactory(cellData -> cellData.getValue().customerContactProperty());
        vehicleModelColumn.setCellValueFactory(cellData -> cellData.getValue().vehicleModelProperty());
        plateNumberColumn.setCellValueFactory(cellData -> cellData.getValue().plateNumberProperty());

        driverTableView.setItems(driverData);
    }
}
