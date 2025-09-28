package application;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import java.io.IOException;
import javafx.scene.layout.AnchorPane;

public class CustomerController {

    @FXML
    private TableView<CustomerInfo> customerTableView;

    @FXML
    private TableColumn<CustomerInfo, String> driverNameColumn;

    @FXML
    private TableColumn<CustomerInfo, String> driverContactColumn;

    @FXML
    private TableColumn<CustomerInfo, String> vehicleModelColumn;

    @FXML
    private TableColumn<CustomerInfo, String> plateNumberColumn;

    @FXML
    private Button logoutButton;

    @FXML
    private AnchorPane rootPane;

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
        loadCustomerData();
    }

    private void loadCustomerData() {
        ObservableList<CustomerInfo> customerData = FXCollections.observableArrayList();
        String query = "SELECT * FROM Customer_View WHERE customer_id = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, userId);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String driverName = resultSet.getString("driver_name");
                String driverContact = resultSet.getString("driver_contact");
                String vehicleModel = resultSet.getString("vehicle_model");
                String plateNumber = resultSet.getString("vehicle_plate_number");

                customerData.add(new CustomerInfo(driverName, driverContact, vehicleModel, plateNumber));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        driverNameColumn.setCellValueFactory(cellData -> cellData.getValue().driverNameProperty());
        driverContactColumn.setCellValueFactory(cellData -> cellData.getValue().driverContactProperty());
        vehicleModelColumn.setCellValueFactory(cellData -> cellData.getValue().vehicleModelProperty());
        plateNumberColumn.setCellValueFactory(cellData -> cellData.getValue().plateNumberProperty());

        customerTableView.setItems(customerData);
    }
}
