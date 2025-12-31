package entity;

/**
 * Task entity representing a small unit of work.
 * Inherits from WorkItem to support Milestone 2 polymorphism.
 */
public class Task extends WorkItem {

    /**
     * Constructor for Task.
     * @param title The name of the task.
     * @param description Details of the work to be done.
     * @param priority Importance level (e.g., High, Medium, Low).
     */
    public Task(String title, String description, String priority) {
        // Correctly calls the super constructor with all 3 required arguments
        super(title, description, priority);
    }
}