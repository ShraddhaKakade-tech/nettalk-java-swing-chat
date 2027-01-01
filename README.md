# NetTalk Swing

A real-time, two-way desktop TCP socket chat application built in Java featuring a **Java Swing** graphical interface, **multithreaded** non-blocking message receiving, and **persistent timestamped chat logging**.

## Features
- **Two-Way TCP Socket Communication:** Connects client and server over TCP port `5100` using `Socket`, `ServerSocket`, `PrintStream`, and `BufferedReader`.
- **Responsive Desktop GUI:** Built with Java Swing (`JFrame`, `BorderLayout`, `JTextArea`, `JScrollPane`, `JTextField`, and `JButton`) supporting both button clicks and `Enter` key submission.
- **Non-Blocking Receiver Thread:** Uses a dedicated background thread alongside `SwingUtilities.invokeLater` so incoming messages appear immediately without freezing the UI.
- **Persistent Chat History:** Automatically appends every sent and received message with timestamps (`yyyy-MM-dd HH:mm:ss`) to `NetTalk_ClientLog.txt` and `NetTalk_ServerLog.txt` for future reference.
- **Graceful Session Termination:** Typing `end` closes all active streams and sockets cleanly.

## Tech Stack
- **Language:** Java (JDK 8+)
- **GUI Framework:** Java Swing & AWT
- **Networking:** `java.net` (TCP Sockets)
- **Concurrency:** `java.lang.Thread` & Swing Event Dispatch Thread
- **File I/O & Time:** `java.io.FileWriter`, `java.time.LocalDateTime`

## How to Compile and Run
1. **Compile both Java files:**
   ```bash
   javac ChatServer.java ChatClient.java
   ```
2. **Start the Server first (Terminal 1):**
   ```bash
   java ChatServer
   ```
3. **Start the Client second (Terminal 2):**
   ```bash
   java ChatClient
   ```
4. **Chat & View Logs:**
   - Type a message in either window and press **Enter** or click **Send**.
   - Check the project folder to view `NetTalk_ServerLog.txt` and `NetTalk_ClientLog.txt`.
   - Type `end` and send to close the connection.
