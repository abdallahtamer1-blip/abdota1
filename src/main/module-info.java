module abdota1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens gui to javafx.fxml; // This allows FXML to find your controllers
    exports gui;
}