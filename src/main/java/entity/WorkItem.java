package entity;

public abstract class WorkItem {
    private String title;
    private String description;
    private String status;
    private String priority;

    public WorkItem(String title, String description, String priority) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = "To Do";
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getPriority() {
        return priority;
    }

    private String assignee;

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }
}