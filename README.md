# Notes Manager - Java File I/O Application

A text-based notes management system built in Java that demonstrates file I/O operations using `FileReader`, `FileWriter`, and `BufferedReader`.

## 📋 Overview

This Notes Manager application allows users to create, read, list, append to, and delete text notes. All notes are stored as individual text files in a dedicated `notes` directory. The application provides a simple command-line interface for easy interaction.

## 🚀 Features

- **Create Notes**: Write new notes with timestamps using `FileWriter`
- **Read Notes**: Display existing notes using `BufferedReader` and `FileReader`
- **List Notes**: View all available notes with file information
- **Append Content**: Add new content to existing notes with timestamps
- **Delete Notes**: Remove unwanted notes from the system
- **Auto-timestamping**: Automatically adds creation and modification timestamps
- **File Safety**: Prevents overwriting without confirmation
- **Input Validation**: Robust error handling and user input validation

## 🛠️ Technologies Used

- **Java**: Core programming language
- **FileWriter**: For writing notes to files
- **FileReader**: For reading file content
- **BufferedReader**: For efficient file reading
- **File I/O Operations**: Complete file management system

## 📁 Project Structure

```
note_maker/
├── NotesManager.java    # Main application file
├── README.md           # This documentation
└── notes/              # Directory for storing note files (created automatically)
    ├── sample_note.txt
    ├── meeting_notes.txt
    └── ...
```

## 🔧 Prerequisites

- Java Development Kit (JDK) 8 or higher
- Command prompt or terminal
- Text editor or IDE (VS Code, IntelliJ IDEA, etc.)

## 💻 Installation & Setup

1. **Clone or Download**: Ensure you have the `NotesManager.java` file in your working directory

2. **Compile the Program**:
   ```bash
   javac NotesManager.java
   ```

3. **Run the Application**:
   ```bash
   java NotesManager
   ```

## 📖 How to Use

### Starting the Application
When you run the program, you'll see a welcome message and the main menu:

```
=================================
    WELCOME TO NOTES MANAGER     
=================================
Manage your text notes easily!

=== NOTES MANAGER MENU ===
1. Create new note
2. Read existing note
3. List all notes
4. Append to existing note
5. Delete note
6. Exit
Enter your choice (1-6):
```

### Menu Options

#### 1. Create New Note
- Enter a title for your note
- Type your content (multiple lines supported)
- Type `END` on a new line to finish
- The note will be saved with a timestamp header

#### 2. Read Existing Note
- Select from a list of available notes
- The entire note content will be displayed
- Shows creation time and any append timestamps

#### 3. List All Notes
- Displays all notes with:
  - Note title
  - File size in bytes
  - Last modification date

#### 4. Append to Existing Note
- Select an existing note
- Add new content with automatic timestamp
- Original content is preserved

#### 5. Delete Note
- Select a note to delete
- Confirmation prompt prevents accidental deletion
- File is permanently removed

#### 6. Exit
- Safely closes the application
- All notes remain saved for future use

## 🔍 Code Features

### File I/O Implementation

**Writing Notes (FileWriter)**:
```java
try (FileWriter writer = new FileWriter(filePath)) {
    writer.write(content.toString());
    System.out.println("Note saved successfully: " + fileName);
} catch (IOException e) {
    System.out.println("Error saving note: " + e.getMessage());
}
```

**Reading Notes (BufferedReader + FileReader)**:
```java
try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
    String line;
    while ((line = reader.readLine()) != null) {
        System.out.println(line);
    }
} catch (IOException e) {
    System.out.println("Error reading note: " + e.getMessage());
}
```

**Appending to Notes**:
```java
try (FileWriter writer = new FileWriter(filePath, true)) {
    writer.write(content.toString());
    System.out.println("Content appended successfully!");
} catch (IOException e) {
    System.out.println("Error appending to note: " + e.getMessage());
}
```

### Key Technical Features

- **Resource Management**: Uses try-with-resources for automatic file closure
- **Error Handling**: Comprehensive IOException handling
- **File Safety**: Checks for existing files before overwriting
- **Input Sanitization**: Removes invalid characters from file names
- **Directory Management**: Automatically creates notes directory
- **Cross-platform**: Works on Windows, Mac, and Linux

## 📝 Sample Usage

### Creating a Note
```
Enter note title: Meeting Notes
Enter note content (type 'END' on a new line to finish):
Today's meeting covered:
- Project timeline discussion
- Resource allocation
- Next steps for implementation
END
Note saved successfully: Meeting_Notes.txt
```

### Reading a Note
```
Available notes:
1. Meeting_Notes
Select note number (1-1): 1

--- Note Content ---
=== Meeting Notes ===
Created: 2025-09-26 14:30:15

Today's meeting covered:
- Project timeline discussion
- Resource allocation
- Next steps for implementation
--- End of Note ---
```

## 🛡️ Error Handling

The application includes robust error handling for:
- File read/write permissions
- Invalid user input
- Missing files
- Directory creation issues
- File system errors

## 🔄 File Format

Notes are saved as plain text files with:
- Header with note title
- Creation timestamp
- Note content
- Append timestamps (when content is added)

Example file content:
```
=== Meeting Notes ===
Created: 2025-09-26 14:30:15

Today's meeting covered:
- Project timeline discussion
- Resource allocation
- Next steps for implementation

--- Appended: 2025-09-26 16:45:22 ---
Additional point: Budget review scheduled for next week
```

## 🚦 Troubleshooting

**Common Issues:**

1. **Compilation Error**: Ensure JDK is properly installed and `javac` is in your PATH
2. **Permission Denied**: Make sure you have write permissions in the directory
3. **File Not Found**: The `notes` directory will be created automatically on first run
4. **Memory Issues**: For very large notes, consider using streaming operations

## 🎯 Learning Outcomes

This project demonstrates:
- File I/O operations in Java
- Exception handling with try-catch blocks
- Resource management with try-with-resources
- User input validation and sanitization
- Menu-driven console applications
- File system operations (create, read, delete)
- String manipulation and formatting
- Date/time handling in Java

## 📄 License

This project is created for educational purposes. Feel free to use and modify as needed.

## 👨‍💻 Author

Created as part of Java File I/O learning objectives using VS Code and Terminal.

---

**Note**: This application stores all notes as plain text files in the `notes` directory. Make sure to backup important notes if needed.