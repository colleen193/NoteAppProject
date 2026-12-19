# Note Management Application

A desktop note-taking and text-editing application developed in Java using Swing. The application allows users to create, edit, open, and save notes through a graphical user interface, with local file storage and unsaved-change protection.

Developed as an Object-Oriented Design and Programming project at Texas State University.

## Features

- Create and edit text-based notes.
- Open existing text files using a graphical file chooser.
- Save notes to local storage.
- Save notes under a new filename using Save As.
- Automatically detect unsaved changes.
- Prompt users to save, discard, or cancel before potentially losing unsaved work.
- Display the current filename and modification status in the window title.
- Display user-friendly error messages when file operations fail.

## Technologies

| Technology | Purpose |
|---|---|
| Java | Application development |
| Java Swing | Graphical user interface |
| Java AWT | Interface layout and event handling |
| Java NIO | File reading and writing |
| Visual Studio Code | Development environment |
| Git and GitHub | Version control |

## Application Architecture

The application follows an object-oriented structure that separates application initialization, interface functionality, and file management into three Java classes.

| Class | Responsibilities |
|---|---|
| NoteApp.java | Application entry point and initialization of the graphical interface on the Swing Event Dispatch Thread. |
| NoteEditorFrame.java | Manages the editor window, menu actions, event listeners, modification tracking, and confirmation dialogs. |
| NoteFileManager.java | Handles local file reading and writing using Java NIO and UTF-8 encoding. |

## Project Structure

```text
NoteAppProject/
├── .vscode/
└── src/
    └── noteapp/
        ├── NoteApp.java
        ├── NoteEditorFrame.java
        └── NoteFileManager.java
```

## Getting Started

### Requirements

- Java Development Kit (JDK) 11 or later
- JDK 21 recommended
- A desktop environment capable of displaying Java Swing applications

No external Java libraries or build tools are required.

### Installation and Execution

Clone the repository:

```bash
git clone https://github.com/colleen193/NoteAppProject.git
cd NoteAppProject
```

Create an output directory:

```bash
mkdir out
```

Compile the Java source files:

```bash
javac -d out src/noteapp/NoteApp.java src/noteapp/NoteEditorFrame.java src/noteapp/NoteFileManager.java
```

Launch the application:

```bash
java -cp out noteapp.NoteApp
```

Alternatively, open the project in Visual Studio Code with the Java Extension Pack installed and run `NoteApp.java`.

## Usage

The application provides a File menu containing the following actions:

| Action | Function |
|---|---|
| New | Create a new blank note. |
| Open | Open an existing text file. |
| Save | Save changes to the current file. |
| Save As | Save the current note to a different file or location. |
| Exit | Close the application. |

An asterisk (*) in the window title indicates that the current note contains unsaved changes.

When a user attempts to create a new note, open another file, or close the application with unsaved changes, a confirmation dialog provides options to save the changes, discard them, or cancel the action.

## Development Concepts

This project demonstrates practical application of:

- Object-oriented programming
- Separation of responsibilities
- Graphical user interface development
- Event-driven programming
- File input and output
- Exception handling
- Application state management
- Data persistence
- User-centered interface behavior

## Future Improvements

- Add search and replace functionality.
- Implement keyboard shortcuts.
- Support multiple open notes through tabs.
- Add automatic saving and recovery.
- Introduce customizable fonts and interface themes.

## Author

**Colleen Moore** — Computer Science student at Texas State University.

Designed and developed the application as an object-oriented programming project, focusing on desktop interface development, persistent file management, and reliable user interaction.
