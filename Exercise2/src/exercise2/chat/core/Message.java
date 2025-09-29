package exercise2.chat.core;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Message {
    private final String fromUser;
    private final String toUser;
    private final String content;
    private final LocalDateTime timestamp;

    public Message(String fromUser, String toUser, String content) {
        this.fromUser = Objects.requireNonNull(fromUser);
        this.toUser = (toUser == null || toUser.isBlank()) ? null : toUser;
        this.content = Objects.requireNonNull(content);
        this.timestamp = LocalDateTime.now();
    }

    public String getFromUser() { return fromUser; }
    public String getToUser() { return toUser; }
    public String getContent() { return content; }
    public LocalDateTime getTimestamp() { return timestamp; }

    public String formatted() {
        String time = timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        if (toUser == null) {
            return String.format("[%s] %s: %s", time, fromUser, content);
        } else {
            return String.format("[%s] %s -> %s (private): %s", time, fromUser, toUser, content);
        }
    }
}
