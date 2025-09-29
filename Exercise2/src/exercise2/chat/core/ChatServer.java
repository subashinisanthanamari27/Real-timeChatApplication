package exercise2.chat.core;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/**
 * ChatServer is a Singleton that manages chat rooms.
 */
public class ChatServer {
    private static final Logger logger = Logger.getLogger(ChatServer.class.getName());

    private static ChatServer instance;

    private final Map<String, ChatRoom> rooms = new ConcurrentHashMap<>();

    private ChatServer() { /* private constructor */ }

    public static synchronized ChatServer getInstance() {
        if (instance == null) instance = new ChatServer();
        return instance;
    }

    public ChatRoom createRoom(String roomId, int historyLimit) {
        return rooms.computeIfAbsent(roomId, id -> {
            logger.info("Creating room: " + id);
            return new ChatRoom(id, historyLimit);
        });
    }

    public ChatRoom getRoom(String roomId) {
        return rooms.get(roomId);
    }

    public boolean roomExists(String roomId) {
        return rooms.containsKey(roomId);
    }

    public List<String> allRooms() {
        return new ArrayList<>(rooms.keySet());
    }
}