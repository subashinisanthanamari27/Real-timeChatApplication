package exercise2.chat.adapter;

import exercise2.chat.core.Message;
import java.util.logging.Logger;

/**
 * Simple console-based adapter that writes messages to the server console.
 * In a real system this would be replaced by WebSocket or HTTP adapters.
 */
public class ConsoleMessageSenderAdapter implements MessageSender {
    private static final Logger logger = Logger.getLogger(ConsoleMessageSenderAdapter.class.getName());

    @Override
    public void send(String recipientName, Message message) {
        System.out.println(">> [" + recipientName + "] " + message.formatted());
        logger.fine("Message delivered to " + recipientName);
    }
}
