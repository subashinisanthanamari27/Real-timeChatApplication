package exercise2.chat.demo;

import exercise2.chat.adapter.ConsoleMessageSenderAdapter;
import exercise2.chat.adapter.MessageSender;
import exercise2.chat.core.*;

import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;

/**
 * Console demo. This is a single-console simulation where one "operator" can register users
 * and perform actions. For a real multi-client system you'd run clients separately and use sockets/websockets.
 */
public class ChatAppDemo {
    private static final Logger logger = Logger.getLogger(ChatAppDemo.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ChatServer server = ChatServer.getInstance();
        MessageSender consoleSender = new ConsoleMessageSenderAdapter();

        System.out.println("Console Chat App Demo");
        while (true) {
            printMainMenu();
            String opt = scanner.nextLine().trim();
            switch (opt) {
                case "1" -> {
                    System.out.print("Enter room ID to create/join: ");
                    String roomId = scanner.nextLine().trim();
                    ChatRoom room = server.createRoom(roomId, 50);
                    System.out.println("Room ready: " + room.getRoomId());
                }
                case "2" -> {
                    System.out.print("Enter room ID to join: ");
                    String roomId = scanner.nextLine().trim();
                    ChatRoom room = server.getRoom(roomId);
                    if (room == null) {
                        System.out.println("Room not found. Create it first.");
                        break;
                    }
                    System.out.print("Enter your username: ");
                    String username = scanner.nextLine().trim();
                    User user = new User(username, consoleSender);
                    boolean added = room.addUser(user);
                    if (added) {
                        System.out.println("Joined room: " + roomId);
                        userSession(scanner, room, user);
                    } else {
                        System.out.println("Could not join. Perhaps username already exists in room.");
                    }
                }
                case "3" -> {
                    System.out.println("Active rooms: " + server.allRooms());
                }
                case "4" -> {
                    System.out.println("Exiting demo. Goodbye!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\nMain Menu:");
        System.out.println("1. Create room");
        System.out.println("2. Join room");
        System.out.println("3. List rooms");
        System.out.println("4. Exit");
        System.out.print("Choose: ");
    }

    private static void userSession(Scanner scanner, ChatRoom room, User user) {
        while (true) {
            System.out.println("\nIn room: " + room.getRoomId() + " | User: " + user.getUsername());
            System.out.println("1. Send public message");
            System.out.println("2. Send private message");
            System.out.println("3. View active users");
            System.out.println("4. View message history");
            System.out.println("5. Leave room");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    System.out.print("Enter message: ");
                    String msg = scanner.nextLine();
                    room.postMessage(new Message(user.getUsername(), null, msg));
                }
                case "2" -> {
                    System.out.print("Enter recipient username: ");
                    String to = scanner.nextLine().trim();
                    System.out.print("Enter message: ");
                    String text = scanner.nextLine();
                    room.postMessage(new Message(user.getUsername(), to, text));
                }
                case "3" -> {
                    List<String> users = room.activeUsers();
                    System.out.println("Active users: " + users);
                }
                case "4" -> {
                    System.out.println("Message history:");
                    room.getHistory().forEach(m -> System.out.println(m.formatted()));
                }
                case "5" -> {
                    room.removeUser(user.getUsername());
                    System.out.println("Left room.");
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }
}