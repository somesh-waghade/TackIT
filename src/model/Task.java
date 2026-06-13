package model;

import model.enums.Priority;
import model.enums.TaskStatus;
import model.enums.TaskType;
import observer.Observer;
import state.TaskState;
import state.TodoState;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Task {
    private final String id;
    private String title;
    private String description;
    private Priority priority;
    private LocalDate dueDate;
    private User assignee;
    private final String projectId;
    private final TaskType type;
    private final List<Comment> comments;
    private TaskState state;
    private final List<Observer> observers;

    protected Task(String id, String title, String description, Priority priority, LocalDate dueDate, String projectId, TaskType type) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.projectId = projectId;
        this.type = type;
        this.comments = new ArrayList<>();
        this.observers = new ArrayList<>();
        // Set initial state to TodoState
        this.state = new TodoState();
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public User getAssignee() {
        return assignee;
    }

    public void setAssignee(User assignee) {
        this.observers.clear();
        this.assignee = assignee;
        if (assignee != null) {
            // Register observers for the new assignee
            this.addObserver(new observer.UserNotificationObserver(assignee));
            this.addObserver(new observer.EmailNotificationObserver(assignee));
        }
    }

    public String getProjectId() {
        return projectId;
    }

    public TaskType getType() {
        return type;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void addComment(Comment comment) {
        this.comments.add(comment);
    }

    public TaskStatus getStatus() {
        return state.getStatus();
    }

    public TaskState getState() {
        return state;
    }

    public void setState(TaskState state) {
        TaskStatus oldStatus = this.state != null ? this.state.getStatus() : null;
        this.state = state;
        if (oldStatus != null && oldStatus != state.getStatus()) {
            notifyObservers("moved to " + state.getStatus());
        }
    }

    // Delegate status updates to State Pattern
    public void nextState() {
        state.next(this);
    }

    public void transitionTo(TaskStatus targetStatus) {
        state.transitionTo(this, targetStatus);
    }

    // Subject implementation
    public void addObserver(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String changeDetails) {
        for (Observer observer : observers) {
            observer.update(this, changeDetails);
        }
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: %s (Priority: %s, Status: %s, Assignee: %s)",
                id, type, title, priority, getStatus(), assignee != null ? assignee.getName() : "Unassigned");
    }
}
