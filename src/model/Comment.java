package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Comment {
    private final User author;
    private final String text;
    private final LocalDateTime timestamp;

    public Comment(User author, String text) {
        this.author = author;
        this.text = text;
        this.timestamp = LocalDateTime.now();
    }

    public User getAuthor() {
        return author;
    }

    public String getText() {
        return text;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "[" + timestamp.format(formatter) + "] " + author.getName() + ": " + text;
    }
}
