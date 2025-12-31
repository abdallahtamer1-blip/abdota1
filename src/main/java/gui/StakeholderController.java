package gui;

import dao.WorkItemDAO;
import entity.WorkItem;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class StakeholderController extends DashboardController {

    @FXML
    private TableView<WorkItem> progressTable;
    @FXML
    private TableColumn<WorkItem, String> titleColumn;
    @FXML
    private TableColumn<WorkItem, String> statusColumn;
    @FXML
    private TableColumn<WorkItem, String> priorityColumn;

    @FXML
    private TextArea feedbackArea;

    private final WorkItemDAO workItemDAO = new WorkItemDAO();

    @FXML
    public void initialize() {
        setupTable();
        loadProgress();
    }

    private void setupTable() {
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        priorityColumn.setCellValueFactory(new PropertyValueFactory<>("priority"));
    }

    private void loadProgress() {
        // In a real app, this might filter for high-level items or general progress
        progressTable.setItems(FXCollections.observableArrayList(workItemDAO.getAllWorkItems()));
    }

    @FXML
    private void handleSubmitFeedback() {
        String feedback = feedbackArea.getText();
        if (feedback != null && !feedback.trim().isEmpty()) {
            System.out.println("Feedback received from Stakeholder: " + feedback);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Thank you for your feedback!");
            feedbackArea.clear();
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Feedback cannot be empty.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
