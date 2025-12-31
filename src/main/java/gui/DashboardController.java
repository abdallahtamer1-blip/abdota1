package gui;

import javafx.fxml.FXML;
import java.io.IOException;

public class DashboardController {

    @FXML
    protected void handleLogout() throws IOException {
        App.setRoot("Login");
    }
}
