package dao;

import entity.Sprint;
import storage.Database;
import java.util.ArrayList;

public class SprintDAO {

    public void addSprint(Sprint sprint) {
        Database.sprints.add(sprint);
    }

    public ArrayList<Sprint> getAllSprints() {
        return Database.sprints;
    }
}