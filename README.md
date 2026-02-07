# Multi-threaded Log Viewer

A Java Swing application that displays real-time logs from multiple threads with color-coded severity levels.

## Overview

LogViewer is a GUI-based log viewer that simulates a multi-threaded logging system. It displays INFO, WARNING, and ERROR messages in a styled text pane with timestamps, each message color-coded based on its severity level.

## Features

- **Multi-threaded Logging**: Three separate threads produce logs at different intervals
  - INFO messages every 500-1000ms
  - WARN messages every 1000-1500ms
  - ERROR messages every 2000-2500ms

- **Color-coded Output**:
  - INFO: Black text
  - WARN: Orange text
  - ERROR: Red text (bold)

- **Timestamps**: Each log entry includes the current time in HH:MM:SS format

- **Auto-scrolling**: The text pane automatically scrolls to show the latest log entry

- **Thread-safe GUI Updates**: Uses `SwingUtilities.invokeLater()` to safely update the UI from multiple threads

## Compilation & Execution

### Compile
```bash
javac LogViewer.java
```

### Run
```bash
java LogViewer
```

## Code Overview

### Main Components

#### LogViewer Class
The main JFrame that contains the log display and manages styling and thread creation.

**Key Methods:**
- `initStyles()`: Defines the color and formatting for each log level
- `log()`: Thread-safe method to append log messages to the text pane
- `startLogThreads()`: Creates and starts three log producer threads
- `main()`: Entry point that creates and displays the GUI

#### LogProducer Inner Class
A Runnable that simulates log production by continuously generating messages at specified intervals.

**Features:**
- Each producer has its own log level and delay
- Uses `Random` to add variance to the delay (±0 to 500ms)
- Runs indefinitely in a while loop
- Increments a message counter for each log entry

### Threading

The application uses three daemon threads:
1. **INFO Producer**: Updates every ~500ms
2. **WARN Producer**: Updates every ~1000ms
3. **ERROR Producer**: Updates every ~2000ms

All threads safely update the GUI by using `SwingUtilities.invokeLater()`, which queues updates on the Event Dispatch Thread.

### GUI Components

- **JTextPane**: Displays styled text logs
- **StyledDocument**: Manages text content and styling
- **JScrollPane**: Provides scrolling functionality
- **Multiple Styles**: Three distinct styles for different log levels

## How It Works

1. The application creates a Swing window with a non-editable text pane
2. Three threads are started, each producing log messages at different intervals
3. Each log message includes:
   - Current timestamp
   - Log level (INFO, WARN, ERROR)
   - Descriptive message with counter
4. Messages are appended to the text pane with appropriate styling
5. The display auto-scrolls to show the latest entry

## Requirements

- Java 8 or higher
- Swing (included in standard Java installation)

## Use Cases

- Learning multi-threaded GUI programming in Java
- Demonstrating thread-safe UI updates
- Simulating real-time log monitoring
- Understanding Swing styling and text components