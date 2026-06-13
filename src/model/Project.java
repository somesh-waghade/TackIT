package model;

import java.util.ArrayList;
import java.util.List;

public class Project {
    private final String id;
    private final String name;
    private final String description;
    private final List<String> taskIds;

    public Project(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.taskIds = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getTaskIds() {
        return taskIds;
    }

    public void addTask(String taskId) {
        if (!taskIds.contains(taskId)) {
            taskIds.add(taskId);
        }
    }

    public void removeTask(String taskId) {
        taskIds.remove(taskId);
    }

    @Override
    public String toString() {
        return "[" + id + "] " + name + " - " + description + " (" + taskIds.size() + " tasks)";
    }
}
