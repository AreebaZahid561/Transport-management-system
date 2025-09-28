package application;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SampleController {

    @FXML
    private TextField userid;

    @FXML
    private PasswordField passid;

    @FXML
    private Button loginButton;

    @FXML
    private Button cancelButton;

    @FXML
    private ChoiceBox<String> roleChoiceBox;

    private Connection connection;

    @FXML
    public void initialize() {
        connection = Main.getConnection();
        roleChoiceBox.getItems().addAll("Admin", "Customer", "Driver");
    }

    @FXML
    private void handleLoginButtonAction(ActionEvent event) {
        String username = userid.getText();
        String password = passid.getText();
        String role = roleChoiceBox.getValue();

        if (role == null) {
            System.out.println("Please select a role.");
            return;
        }

        boolean loginSuccessful = false;
        int userId = -1;

        switch (role) {
            case "Admin":
                userId = checkCredentials(username, password, "Adminn", "adminname", "admin_id");
                if (userId != -1) {
                    loginSuccessful = true;
                    openPage("Admin.fxml", "Admin Page", userId);
                }
                break;
            case "Customer":
                userId = checkCredentials(username, password, "Customerrs", "cusname", "customer_id");
                if (userId != -1) {
                    loginSuccessful = true;
                    openPage("Customer.fxml", "Customer Page", userId);
                }
                break;
            case "Driver":
                userId = checkCredentials(username, password, "Driver", "driname", "driver_id");
                if (userId != -1) {
                    loginSuccessful = true;
                    openPage("Driver.fxml", "Driver Page", userId);
                }
                break;
        }

        if (!loginSuccessful) {
            System.out.println("Invalid credentials");
            // Display an error message or handle invalid login
        }
    }

    @FXML
    private void handleCancelButtonAction(ActionEvent event) {
        // Close the login window
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }

    private int checkCredentials(String username, String password, String tableName, String usernameColumn, String passwordColumn) {
        String query = String.format("SELECT %s FROM %s WHERE %s = ? AND %s = ?", passwordColumn, tableName, usernameColumn, passwordColumn);
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, username);
            statement.setString(2, password);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt(passwordColumn);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    private void openPage(String fxmlFile, String title, int userId) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();

            // Pass the userId to the controller
            if (fxmlFile.equals("Customer.fxml")) {
                CustomerController controller = loader.getController();
                controller.setUserId(userId);
            } else if (fxmlFile.equals("Driver.fxml")) {
                DriverController controller = loader.getController();
                controller.setUserId(userId);
            }

            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();

            // Close the login window
            Stage currentStage = (Stage) loginButton.getScene().getWindow();
            currentStage.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
