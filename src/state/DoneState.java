package state;

import model.Task;
import model.enums.TaskStatus;

public class DoneState implements TaskState {

    @Override
    public void next(Task task) {
        throw new InvalidStateTransitionException("Task is already in DONE state (terminal state)");
    }

    @Override
    public void transitionTo(Task task, TaskStatus targetStatus) {
        if (targetStatus == TaskStatus.DONE) {
            // Already in DONE
        } else {
            throw new InvalidStateTransitionException("Cannot transition task from DONE to " + targetStatus + " (DONE is terminal)");
        }
    }

    @Override
    public TaskStatus getStatus() {
        return TaskStatus.DONE;
    }
}
