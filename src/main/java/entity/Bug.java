package entity;

public class Bug extends WorkItem {
    public Bug(String title, String description, String priority) {
        // Must pass 3 arguments to fix "Expected 3 but found 2"
        super(title, description, priority);
    }
}