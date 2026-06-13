package model;

import model.enums.Priority;
import model.enums.TaskType;

import java.time.LocalDate;

public class BugTask extends Task {
    private String severity;
    private String stepsToReproduce;

    public BugTask(String id, String title, String description, Priority priority, LocalDate dueDate, String projectId, String severity, String stepsToReproduce) {
        super(id, title, description, priority, dueDate, projectId, TaskType.BUG);
        this.severity = severity;
        this.stepsToReproduce = stepsToReproduce;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getStepsToReproduce() {
        return stepsToReproduce;
    }

    public void setStepsToReproduce(String stepsToReproduce) {
        this.stepsToReproduce = stepsToReproduce;
    }

    @Override
    public String toString() {
        return super.toString() + " [Severity: " + severity + ", Steps: " + stepsToReproduce + "]";
    }
}
