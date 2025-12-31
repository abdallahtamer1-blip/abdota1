package service;

import entity.WorkItem; // Fixes "Cannot resolve symbol"
import entity.Developer;
import dao.WorkItemDAO;

public class ProjectService {
    private WorkItemDAO workItemDAO = new WorkItemDAO();

    public void assignTask(WorkItem item, Developer dev) {
        dev.assignTask(item); // Assigns item to developer object
        workItemDAO.addWorkItem(item); // Saves item to database
    }
}