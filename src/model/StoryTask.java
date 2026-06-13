package model;

import model.enums.Priority;
import model.enums.TaskType;

import java.time.LocalDate;

public class StoryTask extends Task {
    private int storyPoints;

    public StoryTask(String id, String title, String description, Priority priority, LocalDate dueDate, String projectId, int storyPoints) {
        super(id, title, description, priority, dueDate, projectId, TaskType.STORY);
        this.storyPoints = storyPoints;
    }

    public int getStoryPoints() {
        return storyPoints;
    }

    public void setStoryPoints(int storyPoints) {
        this.storyPoints = storyPoints;
    }

    @Override
    public String toString() {
        return super.toString() + " [Story Points: " + storyPoints + "]";
    }
}
