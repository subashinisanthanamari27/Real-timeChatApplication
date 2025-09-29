package exercise2.chat.core;

import java.util.*;
import java.util.logging.Logger;

/**
 * ChatRoom is the Subject in Observer pattern.
 * It holds observers (User) and notifies them on new messages.
 * Also keeps a bounded message history.
 */
public class ChatRoom {
    private static final Logger logger = Logger.getLogger(ChatRoom.class.getName());

    private final String roomId;
    private final Map<String, User> users = new LinkedHashMap<>();
    private final Deque<Message> history;

    private final int historyLimit;

    public ChatRoom(String roomId, int historyLimit) {
        this.roomId = Objects.requireNonNull(roomId);
        this.historyLimit = Math.max(10, historyLimit);
        this.history = new ArrayDeque<>(this.historyLimit);
    }

    public String getRoomId() { return roomId; }

    public synchronized boolean addUser(User user) {
        if (users.containsKey(user.getUsername())) {
            logger.info("User already in room: " + user.getUsername());
            return false;
        }
        users.put(user.getUsername(), user);
        broadcastSystemMessage(user.getUsername() + " joined the room.");
        return true;
    }

    public synchronized boolean removeUser(String username) {
        User removed = users.remove(username);
        if (removed != null) {
            broadcastSystemMessage(username + " left the room.");
            return true;
        }
        return false;
    }

    public synchronized List<String> activeUsers() {
        return new ArrayList<>(users.keySet());
    }

    public synchronized void postMessage(Message message) {
        if (history.size() == historyLimit) {
            history.removeFirst();
        }
        history.addLast(message);

        if (message.getToUser() == null) {
            users.values().forEach(u -> u.receive(message));
        } else {
            User recipient = users.get(message.getToUser());
            User sender = users.get(message.getFromUser());
            if (recipient != null) recipient.receive(message);
            if (sender != null && sender != recipient) sender.receive(message);
        }
    }

    public synchronized List<Message> getHistory() {
        return new ArrayList<>(history);
    }

    private void broadcastSystemMessage(String text) {
        Message sys = new Message("SYSTEM", null, text);
        if (history.size() == historyLimit) history.removeFirst();
        history.addLast(sys);
        users.values().forEach(u -> u.receive(sys));
    }
}