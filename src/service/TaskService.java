package service;

import factory.TaskFactory;
import model.Comment;
import model.Project;
import model.Task;
import model.User;
import model.enums.Priority;
import model.enums.TaskStatus;
import model.enums.TaskType;
import repository.ProjectRepository;
import repository.TaskRepository;
import repository.UserRepository;
import state.InvalidStateTransitionException;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class TaskService {
    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, ProjectRepository projectRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    public Task createTask(TaskType type, String title, String description, Priority priority,
                           LocalDate dueDate, String projectId, Map<String, Object> attributes) {
        // Validate project exists
        projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + projectId));

        String id = "TASK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Task task = TaskFactory.createTask(type, id, title, description, priority, dueDate, projectId,
                attributes != null ? attributes : new HashMap<>());
        taskRepository.save(task);

        // Link task to project
        projectRepository.findById(projectId).ifPresent(p -> p.addTask(id));
        System.out.println("Task created: " + task);
        return task;
    }

    public void assignTask(String taskId, String userId) {
        Task task = getTaskById(taskId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));
        task.setAssignee(user);
        taskRepository.save(task);
        System.out.println("Task [" + taskId + "] assigned to " + user.getName());
    }

    public void updateTaskStatus(String taskId, TaskStatus newStatus) {
        Task task = getTaskById(taskId);
        TaskStatus currentStatus = task.getStatus();
        try {
            task.transitionTo(newStatus);
            taskRepository.save(task);
            System.out.println("Task [" + taskId + "] " + currentStatus + " → " + newStatus);
        } catch (InvalidStateTransitionException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void addComment(String taskId, String userId, String text) {
        Task task = getTaskById(taskId);
        User author = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));
        Comment comment = new Comment(author, text);
        task.addComment(comment);
        taskRepository.save(task);
        System.out.println("Comment added to task [" + taskId + "]");
    }

    public void deleteTask(String taskId) {
        Task task = getTaskById(taskId);
        // Remove from project's task list
        projectRepository.findById(task.getProjectId())
                .ifPresent(p -> p.removeTask(taskId));
        taskRepository.deleteById(taskId);
        System.out.println("Task [" + taskId + "] deleted.");
    }

    public List<Task> getTasksByProject(String projectId) {
        return taskRepository.findByProjectId(projectId);
    }

    public List<Task> searchByAssignee(String userId) {
        return taskRepository.findByAssigneeId(userId);
    }

    public List<Task> searchByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    public List<Task> searchByPriority(Priority priority) {
        return taskRepository.findByPriority(priority);
    }

    public Task getTaskById(String taskId) {
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new IllegalArgumentException("Task not found: " + taskId));
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}
