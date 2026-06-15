package factory;

import model.BugTask;
import model.FeatureTask;
import model.StoryTask;
import model.Task;
import model.enums.Priority;
import model.enums.TaskType;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class TaskFactory {

    /**
     * Simple factory method for creating tasks with default values.
     */
    public static Task createTask(TaskType type, String id) {
        return createTask(type, id, "Untitled " + type, "", Priority.LOW, LocalDate.now(), "", new HashMap<>());
    }

    /**
     * Detailed factory method for creating tasks with customized attributes.
     */
    public static Task createTask(TaskType type, String id, String title, String description, 
                                  Priority priority, LocalDate dueDate, String projectId, 
                                  Map<String, Object> attributes) {
        switch (type) {
            case BUG:
                String severity = (String) attributes.getOrDefault("severity", "MINOR");
                String steps = (String) attributes.getOrDefault("steps", "");
                return new BugTask(id, title, description, priority, dueDate, projectId, severity, steps);
            case FEATURE:
                String impact = (String) attributes.getOrDefault("impact", "LOW");
                String ac = (String) attributes.getOrDefault("acceptanceCriteria", "");
                return new FeatureTask(id, title, description, priority, dueDate, projectId, impact, ac);
            case STORY:
                int storyPoints = (int) attributes.getOrDefault("storyPoints", 1);
                return new StoryTask(id, title, description, priority, dueDate, projectId, storyPoints);
            default:
                throw new IllegalArgumentException("Unsupported task type: " + type);
        }
    }
}
