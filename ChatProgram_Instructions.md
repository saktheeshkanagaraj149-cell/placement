# Chat Program — Run Instructions

Program files:

- `chatServer.java` — server (port **1711**)
- `chatClient.java` — client (connects to `localhost`, port **1711**)

Run the commands below in **2 terminals** (PowerShell), from the folder containing
both `.java` files (e.g. `D:\Java`).

## 1. Set JAVA_HOME (only if `javac` is not recognized)

```powershell
cd D:\Java
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
```

## 2. Compile both files

```powershell
javac chatServer.java chatClient.java
```

## 3. Terminal 1 — start the SERVER first

```powershell
java chatServer
```

Wait for the server to start and accept the connection.

## 4. Terminal 2 — start the CLIENT

```powershell
java chatClient
```

## 5. Chat

- Type a message in the client terminal and press **Enter**.
- The server shows `Message from Client : ...`, then type the reply and press **Enter**.
- To stop the chat, type **`end`** on either side.
  Both terminals will show `Chat ended.`

## Note

The `... deprecated API` message while compiling is **not an error** —
the program runs fine. It comes from using `DataInputStream.readLine()`,
which is deprecated but still works.

> **Tip:** Always start the server before the client, and make sure port
> **1711** is free. If the client is started first, it will fail to connect.
