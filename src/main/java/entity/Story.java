package entity;

/**
 * Story entity representing a user requirement.
 * Inherits from WorkItem to support the Milestone 2 polymorphism requirements.
 */
public class Story extends WorkItem {

    /**
     * Constructor for Story.
     * @param title The short name of the story.
     * @param description The detailed "As a user..." requirement.
     * @param priority The importance level (High, Medium, Low).
     */
    public Story(String title, String description, String priority) {
        // Correctly calls the WorkItem parent constructor with 3 arguments
        super(title, description, priority);
    }
}