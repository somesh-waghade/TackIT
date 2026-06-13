package model;

import model.enums.Priority;
import model.enums.TaskType;

import java.time.LocalDate;

public class FeatureTask extends Task {
    private String featureImpact;
    private String acceptanceCriteria;

    public FeatureTask(String id, String title, String description, Priority priority, LocalDate dueDate, String projectId, String featureImpact, String acceptanceCriteria) {
        super(id, title, description, priority, dueDate, projectId, TaskType.FEATURE);
        this.featureImpact = featureImpact;
        this.acceptanceCriteria = acceptanceCriteria;
    }

    public String getFeatureImpact() {
        return featureImpact;
    }

    public void setFeatureImpact(String featureImpact) {
        this.featureImpact = featureImpact;
    }

    public String getAcceptanceCriteria() {
        return acceptanceCriteria;
    }

    public void setAcceptanceCriteria(String acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
    }

    @Override
    public String toString() {
        return super.toString() + " [Impact: " + featureImpact + ", AC: " + acceptanceCriteria + "]";
    }
}
