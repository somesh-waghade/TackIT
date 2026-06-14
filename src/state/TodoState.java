package state;

import model.Task;
import model.enums.TaskStatus;

public class TodoState implements TaskState {

    @Override
    public void next(Task task) {
        task.setState(new InProgressState());
    }

    @Override
    public void transitionTo(Task task, TaskStatus targetStatus) {
        if (targetStatus == TaskStatus.IN_PROGRESS) {
            next(task);
        } else if (targetStatus == TaskStatus.TODO) {
            // Already in TODO
        } else {
            throw new InvalidStateTransitionException("Cannot transition task from TODO to " + targetStatus);
        }
    }

    @Override
    public TaskStatus getStatus() {
        return TaskStatus.TODO;
    }
}
