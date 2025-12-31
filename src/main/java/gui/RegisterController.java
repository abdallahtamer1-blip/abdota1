package gui;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ComboBox;
import models.User;
import services.DataStore;
import java.io.IOException;

public class RegisterController {
    @FXML
    private TextField nameField;
    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private ComboBox<String> roleComboBox;

    @FXML
    public void initialize() {
        roleComboBox.getItems().addAll("Scrum Master", "Stakeholder", "QA Engineer", "Developer");
    }

    @FXML
    private void handleRegister() {
        String name = nameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String role = roleComboBox.getValue();

        if (name == null || name.isEmpty() || email == null || email.isEmpty() || password == null || password.isEmpty()
                || role == null) {
            showAlert("Validation Error", "Please fill all fields!");
            return;
        }

        // 1. Name cannot contain numbers
        if (name.matches(".*\\d.*")) {
            showAlert("Validation Error", "Name cannot contain numbers!");
            return;
        }

        // 2. Email must contain '@'
        if (!email.contains("@")) {
            showAlert("Validation Error", "Email must contain '@'!");
            return;
        }

        // 3. Email must be unique
        if (DataStore.getInstance().userExists(email)) {
            showAlert("Validation Error", "Email is already registered! Please sign in.");
            return;
        }

        User newUser = new User(name, email, password, role);
        DataStore.getInstance().saveUser(newUser);

        showAlert("Success", "User Registered Successfully!");
        try {
            switchToLogin();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String title, String content) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
        if (title.equals("Success")) {
            alert.setAlertType(javafx.scene.control.Alert.AlertType.INFORMATION);
        }
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }

    @FXML
    private void switchToLogin() throws IOException {
        App.setRoot("Login"); // Switch back to Login screen
    }
}