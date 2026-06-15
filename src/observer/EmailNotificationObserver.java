package observer;

import model.Task;
import model.User;

public class EmailNotificationObserver implements Observer {
    private final User user;

    public EmailNotificationObserver(User user) {
        this.user = user;
    }

    @Override
    public void update(Task task, String changeDetails) {
        System.out.println("[EMAIL] Sent to " + user.getEmail() + ": Task [" + task.getId() + "] " + task.getTitle() + " has been " + changeDetails + ".");
    }
}
