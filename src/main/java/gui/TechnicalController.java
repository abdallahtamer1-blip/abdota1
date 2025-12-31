package gui;

import dao.WorkItemDAO;
import entity.Bug;
import entity.Developer;
import entity.WorkItem;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import models.User;
import services.DataStore;

public class TechnicalController extends DashboardController {

    @FXML
    private TableView<WorkItem> assignedTable;
    @FXML
    private TableColumn<WorkItem, String> titleColumn;
    @FXML
    private TableColumn<WorkItem, String> statusColumn;
    @FXML
    private TableColumn<WorkItem, String> priorityColumn;

    @FXML
    private ChoiceBox<String> statusBox;

    @FXML
    private TextField bugTitleField;
    @FXML
    private TextArea bugDescField;
    @FXML
    private ChoiceBox<String> bugPriorityBox;

    private final WorkItemDAO workItemDAO = new WorkItemDAO();
    private User currentUser;

    @FXML
    public void initialize() {
        try {
            System.out.println("TechnicalController: Initializing dashboard...");
            setupTable();
            loadTasks();

            if (statusBox != null) {
                statusBox.setItems(FXCollections.observableArrayList("To Do", "In Progress", "Done"));
            } else {
                System.err.println("TechnicalController Error: statusBox is NULL");
            }

            if (bugPriorityBox != null) {
                bugPriorityBox.setItems(FXCollections.observableArrayList("High", "Medium", "Low"));
                bugPriorityBox.setValue("Medium");
            } else {
                System.err.println("TechnicalController Error: bugPriorityBox is NULL");
            }
            System.out.println("TechnicalController: Initialization complete.");
        } catch (Exception e) {
            System.err.println("TechnicalController Error during initialize:");
            e.printStackTrace();
        }
    }

    private void setupTable() {
        if (assignedTable == null) {
            System.err.println("TechnicalController Error: assignedTable is NULL");
            return;
        }
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        priorityColumn.setCellValueFactory(new PropertyValueFactory<>("priority"));

        // Listener to update status box when a task is selected
        assignedTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && statusBox != null) {
                statusBox.setValue(newVal.getStatus());
            }
        });
    }

    private void loadTasks() {
        // Ideally filter by assignedTo == currentUser
        assignedTable.setItems(FXCollections.observableArrayList(workItemDAO.getAllWorkItems()));
    }

    @FXML
    private void handleUpdateStatus() {
        WorkItem selected = assignedTable.getSelectionModel().getSelectedItem();
        String newStatus = statusBox.getValue();

        if (selected != null && newStatus != null) {
            selected.setStatus(newStatus);
            System.out.println("Updating task " + selected.getTitle() + " to " + newStatus);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Status Updated!");
            assignedTable.refresh(); // Visual refresh
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Select a task and status first.");
        }
    }

    @FXML
    private void handleReportBug() {
        String title = bugTitleField.getText();
        String desc = bugDescField.getText();
        String priority = bugPriorityBox.getValue();

        if (title != null && !title.isEmpty() && desc != null && !desc.isEmpty()) {
            Bug bug = new Bug(title, desc, priority);
            workItemDAO.addWorkItem(bug);
            showAlert(Alert.AlertType.INFORMATION, "Reported", "Bug reported successfully!");
            bugTitleField.clear();
            bugDescField.clear();
            loadTasks(); // Refresh list to show new bug
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Please fill bug details.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
