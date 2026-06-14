package state;

import model.Task;
import model.enums.TaskStatus;

public class InProgressState implements TaskState {

    @Override
    public void next(Task task) {
        task.setState(new InReviewState());
    }

    @Override
    public void transitionTo(Task task, TaskStatus targetStatus) {
        if (targetStatus == TaskStatus.IN_REVIEW) {
            next(task);
        } else if (targetStatus == TaskStatus.IN_PROGRESS) {
            // Already in IN_PROGRESS
        } else {
            throw new InvalidStateTransitionException("Cannot transition task from IN_PROGRESS to " + targetStatus);
        }
    }

    @Override
    public TaskStatus getStatus() {
        return TaskStatus.IN_PROGRESS;
    }
}
