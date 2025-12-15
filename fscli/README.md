# FSCLI - File System Command-Line Interpreter

FSCLI is a file system command-line interpreter written in Java. It provides a shell-like interface to interact with the file system, supporting common commands like `ls`, `cd`, `mkdir`, `rm`, etc. The application has a graphical user interface built with JavaFX.

## Features

*   A shell-like command-line interface.
*   Support for common file system commands:
    *   `cd`: Change directory
    *   `clear`: Clear the console
    *   `help`: Display help information
    *   `ln`: Create symbolic and hard links
    *   `ls`: List directory contents
    *   `mkdir`: Create directories
    *   `mv`: Move or rename files and directories
    *   `pwd`: Print working directory
    *   `rm`: Remove files
    *   `rmdir`: Remove empty directories
    *   `touch`: Create empty files
*   Internationalization support (English and Italian).
*   Command history.
*   State persistence between sessions.

## Getting Started

These instructions will get you a copy of the project up and running on your local machine for development and testing purposes.

### Prerequisites

*   Java Development Kit (JDK) 17 or later.
*   Apache Maven.

### Building

1.  Clone the repository:
    ```sh
    git clone https://gitlab-edu.supsi.ch/dti-isin/labingsw/labingsw02/2025-2026/fscli/Gruppo_02.git
    cd Gruppo_02/fscli
    ```

2.  Build the project using Maven:
    ```sh
    mvn clean package
    ```

    This will compile the source code, run tests, and package the application into a single executable JAR file with dependencies. The final JAR will be located in the `frontend/target/` directory, named `fscli-jar-with-dependencies.jar`.

### Running

Once the project is built, you can run the application using the following command from the `fscli` directory:

```sh
java -jar frontend/target/fscli-jar-with-dependencies.jar
```

## Project Structure

The project is divided into two main modules:

*   `backend`: Contains the core logic for file system operations, command processing, and persistence.
*   `frontend`: Provides the graphical user interface using JavaFX.

```
fscli/
├── backend/
│   ├── src/
│   └── pom.xml
└── frontend/
    ├── src/
    └── pom.xml
```

## Authors

*   Lorenzo Figatti
*   Gabriele Algisi
*   Matthias Iannarella