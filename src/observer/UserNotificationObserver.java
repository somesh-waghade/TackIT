package observer;

import model.Task;
import model.User;

public class UserNotificationObserver implements Observer {
    private final User user;

    public UserNotificationObserver(User user) {
        this.user = user;
    }

    @Override
    public void update(Task task, String changeDetails) {
        System.out.println("Notification:\nUser " + user.getName() + " has been notified.");
    }
}
