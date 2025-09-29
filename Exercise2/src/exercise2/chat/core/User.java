package exercise2.chat.core;

import exercise2.chat.adapter.MessageSender;
import java.util.Objects;
import java.util.logging.Logger;

/**
 * Represents a connected user. User acts as Observer: ChatRoom notifies users with Message objects.
 * Delivery uses MessageSender (Adapter) so this class doesn't care about transport details.
 */
public class User {
    private static final Logger logger = Logger.getLogger(User.class.getName());

    private final String username;
    private final MessageSender sender;

    public User(String username, MessageSender sender) {
        this.username = Objects.requireNonNull(username);
        this.sender = Objects.requireNonNull(sender);
    }

    public String getUsername() { return username; }

    /**
     * Called by ChatRoom when a message is available for this user.
     */
    public void receive(Message message) {
        try {
            sender.send(username, message);
        } catch (Exception e) {
            logger.severe("Failed to deliver message to " + username + ": " + e.getMessage());
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        User other = (User) o;
        return username.equals(other.username);
    }

    @Override
    public int hashCode() { return username.hashCode(); }
}