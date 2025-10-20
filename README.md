# Simulated Filesystem Terminal Interface

## What is this Project?
This project provides a simple terminal interface to interact with a simulated filesystem. Users can issue UNIX-like commands to create, manage, and manipulate files and directories. This system supports essential filesystem operations like creating files, directories, and navigating the directory structure.

## What Can It Do?
- **Create a New Simulated Filesystem**: Initialize an empty filesystem.
- **Persist Filesystem**: Save the current state of the filesystem to a text file.
- **Load Filesystem**: Load a previously saved filesystem.
- **Command Interpretation**: Users can enter commands to interact with the filesystem, such as `pwd`, `mkdir`, `ls`, `rm`, and more.
- **Display Help**: The system provides help for available commands using `help`.
- **Feedback**: After every command, the system gives feedback (e.g., error messages or success notifications).

## Supported Commands:
- **pwd**: Print the current working directory.
- **touch FILE**: Create an empty file.
- **mkdir DIRECTORY**: Create a new directory.
- **cd DIRECTORY**: Change the current directory.
- **rm FILE**: Remove a file.
- **rmdir DIRECTORY**: Remove an empty directory.
- **mv SOURCE DESTINATION**: Move or rename a file/directory.
- **ln [-s] TARGET LINK_NAME**: Create a symbolic link.
- **ls [-i]**: List directory contents, with options.
- **clear**: Clear the terminal screen.
- **help**: Show a list of available commands with their descriptions.

## How to Use It:
[To Complete]

## Non-functional Requirements:
- The application should work on all major operating systems: Windows, macOS, and Linux.
- The terminal output should adjust dynamically based on the width of the terminal window.
- User preferences (e.g., language, terminal size) should be saved in a human-readable text file and should persist between sessions.

## Architecture:
This application follows the **MVC** (Model-View-Controller) architecture:
- **Model**: Represents the filesystem and its operations.
- **View**: The terminal interface where users interact with the system.
- **Controller**: Handles user input and updates the model and view accordingly.

## Packaging and Distribution:
- The system is packaged as a self-contained **JAR file**, which can be executed directly from the terminal.

## License:
This software is a school project for SUPSI and is not for commercial use.

## Contact Us:
| **Name**              | **Email address**                     |
|-----------------------|---------------------------------------|
| *Lorenzo Figatti*     | lorenzo.figatti@student.supsi.ch |
| *Gabriele Algisi*     | gabriele.algisi@student.supsi.ch      |
| *Matthias Iannarella* | matthias.iannarella@student.supsi.ch  |
