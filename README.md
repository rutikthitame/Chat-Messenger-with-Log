#  Chat Messenger

A simple **Client–Server Chat Application** written in Java using TCP sockets.  
This project demonstrates basic networking concepts, file handling, and console-based communication between two programs.

---

##  Project Overview
- The project consists of two programs:
  - **ChatServerX** → Listens for a client connection on port **5100**, receives messages, replies, and logs chat to `ChatLog.txt`.
  - **ChatClientX** → Connects to the server, sends messages, receives replies, and logs chat to `ChatLog.txt`.

- Both client and server maintain a **shared chat log file** for message history.

---

##  Features
- Bidirectional communication between client and server.
- Messages are stored in a `ChatLog.txt` file for later review.
- Graceful termination using the `end` command from the client side.
- Uses **TCP sockets** for reliable message transfer.
- Simple **console-based user interface**.

---

##  Learning Outcomes
By working on this project, you will learn:
- Basics of **Java Socket Programming**.
- Handling **input/output streams**.
- Writing logs into a file with `BufferedWriter`.
- Using **try-with-resources** for safe file handling.
- Fundamentals of **client-server communication**.

---

##  Requirements
- Java JDK 8 or later
- Any text editor / IDE (VS Code, IntelliJ, Eclipse, etc.)

---
