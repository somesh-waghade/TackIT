package state;

import model.Task;
import model.enums.TaskStatus;

public class InReviewState implements TaskState {

    @Override
    public void next(Task task) {
        task.setState(new DoneState());
    }

    @Override
    public void transitionTo(Task task, TaskStatus targetStatus) {
        if (targetStatus == TaskStatus.DONE) {
            next(task);
        } else if (targetStatus == TaskStatus.IN_REVIEW) {
            // Already in IN_REVIEW
        } else {
            throw new InvalidStateTransitionException("Cannot transition task from IN_REVIEW to " + targetStatus);
        }
    }

    @Override
    public TaskStatus getStatus() {
        return TaskStatus.IN_REVIEW;
    }
}
