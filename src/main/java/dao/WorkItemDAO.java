package dao;

import entity.WorkItem;
import storage.Database;
import java.util.ArrayList;

public class WorkItemDAO {
    public void addWorkItem(WorkItem item) {
        Database.workItems.add(item); // Saves to in-memory list
    }

    public ArrayList<WorkItem> getAllWorkItems() {
        return Database.workItems;
    }
}