package gui;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;
import models.User;
import services.DataStore;
import java.io.IOException;

public class LoginController {
    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    @FXML
    private void handleLogin() throws IOException {
        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please enter all fields!");
            return;
        }

        User user = DataStore.getInstance().authenticate(email, password);

        if (user != null) {
            System.out.println("Login Successful: " + user.getName() + " [Role: " + user.getRole() + "]");
            errorLabel.setText(""); // Clear error
            String fxml = "";
            switch (user.getRole()) {
                case "Scrum Master":
                    fxml = "ScrumMasterDashboard";
                    break;
                case "Stakeholder":
                    fxml = "StakeholderDashboard";
                    break;
                case "QA Engineer":
                    fxml = "QADashboard";
                    break;
                case "Developer":
                    fxml = "DeveloperDashboard";
                    break;
                default:
                    System.out.println("Error: Unknown Role '" + user.getRole() + "'");
                    errorLabel.setText("Unknown Role!");
                    return;
            }
            System.out.println("Attempting to load: " + fxml + ".fxml");
            try {
                App.setRoot(fxml);
                System.out.println("Successfully loaded: " + fxml + ".fxml");
            } catch (IOException e) {
                e.printStackTrace();
                errorLabel.setText("Error loading dashboard!");
                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                        javafx.scene.control.Alert.AlertType.ERROR);
                alert.setTitle("Load Error");
                alert.setHeaderText("Cannot load " + fxml);
                alert.setContentText(e.getMessage() + "\n" + e.getCause());
                alert.showAndWait();
            }
        } else {
            System.out.println("Invalid Credentials!");
            errorLabel.setText("Invalid Email or Password!");
        }
    }

    @FXML
    private void switchToRegister() throws IOException {
        App.setRoot("Register"); // Switch to Register screen
    }
}