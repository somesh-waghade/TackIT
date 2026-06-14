package state;

import model.Task;
import model.enums.TaskStatus;

public interface TaskState {
    void next(Task task);
    void transitionTo(Task task, TaskStatus targetStatus);
    TaskStatus getStatus();
}
