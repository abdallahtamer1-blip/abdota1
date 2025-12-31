package entity;

import java.util.ArrayList;

public class Developer extends User {
    // This list stores the work items assigned to the developer
    private ArrayList<WorkItem> assignedTasks = new ArrayList<>();

    public Developer(String name, String email, String role) {
        super(name, email, role); // Matches 3-arg requirement in AuthService
    }

    // This method FIXES the error in ProjectService.java
    public void assignTask(WorkItem item) {
        this.assignedTasks.add(item);
    }
}