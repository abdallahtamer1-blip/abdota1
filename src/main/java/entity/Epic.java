package entity;

/**
 * Epic entity representing a large body of work.
 * Extends WorkItem to inherit shared attributes like title and status.
 */
public class Epic extends WorkItem {

    /**
     * Constructor for Epic.
     * Passes parameters to the WorkItem superclass.
     */
    public Epic(String title, String description, String priority) {
        // Corrects the 'Expected 3 arguments but found 2' error seen in your Bug.java
        super(title, description, priority);
    }
}