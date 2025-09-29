package exercise2.chat.adapter;

import exercise2.chat.core.Message;

public interface MessageSender {
    /**
     * Deliver a message to a target "client" (the adapter decides how to show it).
     * @param recipientName the user who should receive the message
     * @param message the message object
     */
    void send(String recipientName, Message message);
}