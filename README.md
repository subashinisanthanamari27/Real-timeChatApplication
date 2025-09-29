# Real-time Chat Application

A console-based chat system demonstrating **Observer**, **Singleton**, and **Adapter** design patterns in Java.

## EXERCISE 1 - Problem Statement on Design Patterns

#### Two use cases to demonstrate two behavioural design patterns

* **Observer** – Stock Market Notifications
* **Strategy** – Payment Processing

#### Two use cases to demonstrate two creational design patterns

* **Builder** – Report Generator
* **Prototype** – NPC Cloning

#### Two use cases to demonstrate two structural design patterns

* **Decorator** – Text Formatting
* **Facade** – Home Automation

## EXERCISE 2: Real-time Chat Application Programming Exercise

**This console-based application simulates a real-time chat system where users can create or join chat rooms, send and receive messages, and view active users.**

### Features

* **Create/Join Chat Rooms** by room ID
* **Send & Receive Messages** in real-time (Observer Pattern)
* **Active Users List** displayed per room
* **Private Messaging** (optional) between users
* **Message History** so chats persist if a user rejoins

### Design Patterns Used

* **Observer Pattern (Behavioral):**
  ChatRoom is the Subject → notifies Users (Observers) whenever a new message is posted.

* **Singleton Pattern (Creational):**
  ChatServer is the Singleton → ensures only one global instance manages all rooms.

* **Adapter Pattern (Structural):**
  MessageSender is the interface → ConsoleMessageSenderAdapter delivers messages to the console (extensible to WebSocket/HTTP).

### How to Run (Exercise 2)

1. **Compile all files**

   ```bash
   javac exercise2/chat/core/*.java exercise2/chat/adapter/*.java exercise2/chat/demo/*.java
   ```

2. **Run main class**

   ```bash
   java exercise2.chat.demo.ChatAppDemo
   ```

## Screenshots

### 1. Create Room

![create-room](https://github.com/user-attachments/assets/331be1b8-72d0-49e8-a483-7cd9064aec50)


### 2. Join Room

![join-room](https://github.com/user-attachments/assets/ab1056da-2206-49af-b3c3-e00ec4c57979)


### 3. Send Public Message

![send-public-message](https://github.com/user-attachments/assets/50436e21-2144-4c2f-acfd-1f8ca354cbc9)


### 4. View Message History

![view-message-history](https://github.com/user-attachments/assets/e6037b8e-3e74-4535-a064-6156c23158de)


### 5. Leave Room

![leave-room](https://github.com/user-attachments/assets/d8ac1c98-fe8a-428c-997a-03ae97dfe695)


## Contact

For any questions or suggestions, please reach out:
**[[subashinisanthanamari27@gmail.com](mailto:subashinisanthanamari27@gmail.com)]**


