package entity;

import java.util.ArrayList;
import java.util.Date;

public class Sprint {
    private Date startDate;
    private Date endDate;
    private String objective;
    private ArrayList<User> assignedTeam = new ArrayList<>();
    private ArrayList<WorkItem> items = new ArrayList<>();

    public Sprint(Date start, Date end, String objective) {
        this.startDate = start;
        this.endDate = end;
        this.objective = objective;
    }

    public String getObjective() { return objective; }
}