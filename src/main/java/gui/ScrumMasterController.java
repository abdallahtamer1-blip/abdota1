package gui;

import dao.WorkItemDAO;
import entity.Sprint;
import entity.User;
import entity.WorkItem;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import services.DataStore;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class ScrumMasterController extends DashboardController {

    @FXML
    private TextField sprintGoalField;
    @FXML
    private DatePicker startDatePicker;
    @FXML
    private DatePicker endDatePicker;

    @FXML
    private TableView<WorkItem> backlogTable;
    @FXML
    private TableColumn<WorkItem, String> titleColumn;
    @FXML
    private TableColumn<WorkItem, String> statusColumn;
    @FXML
    private TableColumn<WorkItem, String> priorityColumn;

    @FXML
    private ComboBox<String> assigneeBox; // In real app, ComboBox<User>

    private final WorkItemDAO workItemDAO = new WorkItemDAO();

    @FXML
    public void initialize() {
        setupTable();
        loadBacklog();
        // Load users for assignment - dummy data for now
        assigneeBox.setItems(FXCollections.observableArrayList("Developer 1", "Developer 2", "QA 1"));
    }

    private void setupTable() {
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        priorityColumn.setCellValueFactory(new PropertyValueFactory<>("priority"));
    }

    private void loadBacklog() {
        // Load all items that are not in a sprint (To Do)
        backlogTable.setItems(FXCollections.observableArrayList(workItemDAO.getAllWorkItems()));
    }

    @FXML
    private void handleCreateSprint() {
        String goal = sprintGoalField.getText();
        LocalDate startLocal = startDatePicker.getValue();
        LocalDate endLocal = endDatePicker.getValue();

        if (goal != null && !goal.isEmpty() && startLocal != null && endLocal != null) {
            Date start = Date.from(startLocal.atStartOfDay(ZoneId.systemDefault()).toInstant());
            Date end = Date.from(endLocal.atStartOfDay(ZoneId.systemDefault()).toInstant());

            Sprint sprint = new Sprint(start, end, goal);
            // Save sprint logic here...

            showAlert(Alert.AlertType.INFORMATION, "Success", "Sprint '" + goal + "' created!");
            sprintGoalField.clear();
            startDatePicker.setValue(null);
            endDatePicker.setValue(null);
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Please fill all sprint details.");
        }
    }

    @FXML
    private void handleAssignTask() {
        WorkItem selectedTask = backlogTable.getSelectionModel().getSelectedItem();
        String assignee = assigneeBox.getValue();

        if (selectedTask != null && assignee != null) {
            selectedTask.setAssignee(assignee);
            System.out.println("Assigned " + selectedTask.getTitle() + " to " + assignee);
            showAlert(Alert.AlertType.INFORMATION, "Assigned", "Task assigned to " + assignee);
            backlogTable.refresh();
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Select a task and an assignee.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
