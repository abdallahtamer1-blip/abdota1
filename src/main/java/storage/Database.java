package storage;

import entity.User;
import entity.WorkItem;
import entity.Sprint;
import java.util.ArrayList;

/**
 * Global data storage for the application.
 * Uses static lists to ensure data persists across different screens.
 */
public class Database {
    // List to store all registered users (Scrum Masters, Developers, etc.)
    public static ArrayList<User> users = new ArrayList<>();

    // List to store all created work items (Bugs, Stories, Tasks)
    public static ArrayList<WorkItem> workItems = new ArrayList<>();

    // List to store sprints for Milestone 2
    public static ArrayList<Sprint> sprints = new ArrayList<>();

    /**
     * Optional: Pre-fill the database with a test user to test the Login page immediately.
     */
    static {
        // You can add a default user here for testing the Login screen
        // users.add(new Developer("Admin", "admin@test.com", "Developer"));
    }
}