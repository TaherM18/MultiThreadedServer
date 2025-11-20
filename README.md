# Multi-Threaded Java Server

A foundational project demonstrating multi-threaded server-client communication in Java. This project showcases core backend development concepts including socket programming, thread management, and error handling.

## Project Overview

This project implements a simple multi-threaded server that accepts multiple client connections simultaneously and a client that spawns multiple threads to connect to the server. Each client connection is handled by a separate thread on the server side, allowing concurrent request processing.

## Architecture

### Server (`Server.java`)
- **Port**: 8010 (configurable)
- **Timeout**: 10 seconds
- **Behavior**: 
  - Listens for incoming client connections on port 8010
  - Creates a new thread for each accepted connection
  - Sends a "Hello from server" message to each connected client
  - Gracefully closes connections after communication

### Client (`Client.java`)
- **Host**: localhost
- **Port**: 8010
- **Behavior**:
  - Spawns 100 concurrent threads
  - Each thread connects to the server independently
  - Receives and prints the server's response
  - Handles connection errors gracefully

## Features

- **Multi-threading**: Both server and client use threads to handle concurrent operations
- **Error Logging**: Both applications log errors to dedicated log files:
  - `server_errors.log` - Server-side exceptions
  - `client_errors.log` - Client-side exceptions
- **Exception Handling**: Comprehensive try-catch blocks for robust error management
- **Consumer Pattern**: Server uses Java's `Consumer` functional interface for clean code organization

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- A terminal or command prompt

## How to Run

### 1. Compile the Code

Navigate to the `MultiThreaded` directory and compile both files:

```bash
cd MultiThreaded
javac Server.java
javac Client.java
```

### 2. Start the Server

In one terminal window, start the server:

```bash
java Server
```

You should see:
```
Server is listening on port: 8010
```

### 3. Run the Client

In another terminal window, run the client:

```bash
java Client
```

The client will spawn 100 threads, each attempting to connect to the server. You should see output like:
```
Response from Server: Hello from server
Response from Server: Hello from server
...
```

## Key Learning Concepts

### Multi-Threading
- Using `Thread` class and `Runnable` interface
- Creating and starting multiple threads
- Thread-safe operations with sockets

### Socket Programming
- `Socket` and `ServerSocket` classes
- TCP/IP communication between client and server
- Input/Output streams for data exchange

### Functional Programming
- `Consumer` functional interface for handling client connections
- Lambda expressions in Java

### Resource Management
- Proper closing of sockets and streams
- File I/O for logging
- Exception handling and recovery

## Project Structure

```
MultiThreaded/
├── Server.java      # Multi-threaded server implementation
├── Client.java      # Multi-threaded client implementation
└── README.md        # This file
```

## Error Handling

Both applications create log files to track errors:
- Errors are logged to `server_errors.log` and `client_errors.log`
- Console output also displays error messages for immediate feedback
- File creation is automatic if logs don't exist

## Potential Improvements

- Add command-line arguments for configurable host and port
- Implement a protocol for client-server communication
- Add request/response handlers for different message types
- Implement connection pooling on the server
- Add graceful shutdown mechanism (e.g., with a stop command)
- Use try-with-resources for automatic resource cleanup
- Add unit tests for reliability verification

## Common Issues

### "Address already in use" Error
If you see `Address already in use`, port 8010 is occupied. Either:
- Wait a few seconds and try again
- Modify the `PORT` constant in the code to use a different port
- Kill the process using the port

### Connection Refused
Ensure the server is running before starting the client.

## Notes for Learning

This project demonstrates the basics of backend development:
1. **Server fundamentals**: How to listen for and accept connections
2. **Concurrency**: Handling multiple clients simultaneously
3. **Network I/O**: Sending and receiving data over sockets
4. **Thread lifecycle**: Creating, starting, and managing threads

Use this as a foundation to explore more advanced topics like:
- Servlet containers (Tomcat, Jetty)
- Web frameworks (Spring Boot)
- Async/await patterns with CompletableFuture
- Non-blocking I/O (NIO)

## License

This is a learning project.
