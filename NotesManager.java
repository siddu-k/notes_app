package note_maker;

import java.io.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Text-based Notes Manager Application
 * Features: Create, read, list, delete notes with file I/O operations
 * Uses FileWriter for writing and BufferedReader/FileReader for reading
 */
public class NotesManager {
    private static final String NOTES_DIRECTORY = "notes";
    private static final String FILE_EXTENSION = ".txt";
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        NotesManager notesManager = new NotesManager();
        notesManager.createNotesDirectory();
        notesManager.showWelcomeMessage();
        notesManager.runApplication();
    }
    
    /**
     * Creates the notes directory if it doesn't exist
     */
    private void createNotesDirectory() {
        File directory = new File(NOTES_DIRECTORY);
        if (!directory.exists()) {
            directory.mkdirs();
            System.out.println("Created notes directory: " + NOTES_DIRECTORY);
        }
    }
    
    /**
     * Displays welcome message
     */
    private void showWelcomeMessage() {
        System.out.println("=================================");
        System.out.println("    WELCOME TO NOTES MANAGER     ");
        System.out.println("=================================");
        System.out.println("Manage your text notes easily!");
        System.out.println();
    }
    
    /**
     * Main application loop
     */
    private void runApplication() {
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getUserChoice();
            
            switch (choice) {
                case 1:
                    createNote();
                    break;
                case 2:
                    readNote();
                    break;
                case 3:
                    listAllNotes();
                    break;
                case 4:
                    appendToNote();
                    break;
                case 5:
                    deleteNote();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using Notes Manager!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            if (running) {
                pressEnterToContinue();
            }
        }
    }
    
    /**
     * Displays the main menu
     */
    private void displayMenu() {
        System.out.println("\n=== NOTES MANAGER MENU ===");
        System.out.println("1. Create new note");
        System.out.println("2. Read existing note");
        System.out.println("3. List all notes");
        System.out.println("4. Append to existing note");
        System.out.println("5. Delete note");
        System.out.println("6. Exit");
        System.out.print("Enter your choice (1-6): ");
    }
    
    /**
     * Gets user choice with input validation
     */
    private int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    /**
     * Creates a new note using FileWriter
     */
    private void createNote() {
        System.out.println("\n=== CREATE NEW NOTE ===");
        System.out.print("Enter note title: ");
        String title = scanner.nextLine().trim();
        
        if (title.isEmpty()) {
            System.out.println("Note title cannot be empty!");
            return;
        }
        
        String fileName = sanitizeFileName(title) + FILE_EXTENSION;
        String filePath = NOTES_DIRECTORY + File.separator + fileName;
        
        // Check if file already exists
        File file = new File(filePath);
        if (file.exists()) {
            System.out.print("Note already exists! Overwrite? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            if (!response.equals("y") && !response.equals("yes")) {
                System.out.println("Note creation cancelled.");
                return;
            }
        }
        
        System.out.println("Enter note content (type 'END' on a new line to finish):");
        StringBuilder content = new StringBuilder();
        String line;
        
        // Add timestamp header
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        content.append("=== ").append(title).append(" ===\n");
        content.append("Created: ").append(now.format(formatter)).append("\n\n");
        
        // Read note content
        while (!(line = scanner.nextLine()).equals("END")) {
            content.append(line).append("\n");
        }
        
        // Write to file using FileWriter
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(content.toString());
            System.out.println("Note saved successfully: " + fileName);
        } catch (IOException e) {
            System.out.println("Error saving note: " + e.getMessage());
        }
    }
    
    /**
     * Reads an existing note using BufferedReader and FileReader
     */
    private void readNote() {
        System.out.println("\n=== READ NOTE ===");
        String fileName = selectNoteFile();
        
        if (fileName == null) {
            return;
        }
        
        String filePath = NOTES_DIRECTORY + File.separator + fileName;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            System.out.println("\n--- Note Content ---");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("--- End of Note ---");
        } catch (IOException e) {
            System.out.println("Error reading note: " + e.getMessage());
        }
    }
    
    /**
     * Lists all available notes
     */
    private void listAllNotes() {
        System.out.println("\n=== ALL NOTES ===");
        File directory = new File(NOTES_DIRECTORY);
        File[] files = directory.listFiles((dir, name) -> name.endsWith(FILE_EXTENSION));
        
        if (files == null || files.length == 0) {
            System.out.println("No notes found.");
            return;
        }
        
        System.out.println("Found " + files.length + " note(s):");
        for (int i = 0; i < files.length; i++) {
            String fileName = files[i].getName();
            String title = fileName.substring(0, fileName.lastIndexOf('.'));
            long size = files[i].length();
            Date lastModified = new Date(files[i].lastModified());
            
            System.out.printf("%d. %s (Size: %d bytes, Modified: %s)%n", 
                i + 1, title, size, lastModified.toString());
        }
    }
    
    /**
     * Appends content to an existing note
     */
    private void appendToNote() {
        System.out.println("\n=== APPEND TO NOTE ===");
        String fileName = selectNoteFile();
        
        if (fileName == null) {
            return;
        }
        
        String filePath = NOTES_DIRECTORY + File.separator + fileName;
        
        System.out.println("Enter content to append (type 'END' on a new line to finish):");
        StringBuilder content = new StringBuilder();
        String line;
        
        // Add timestamp for append
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        content.append("\n--- Appended: ").append(now.format(formatter)).append(" ---\n");
        
        while (!(line = scanner.nextLine()).equals("END")) {
            content.append(line).append("\n");
        }
        
        // Append to file using FileWriter with append mode
        try (FileWriter writer = new FileWriter(filePath, true)) {
            writer.write(content.toString());
            System.out.println("Content appended successfully!");
        } catch (IOException e) {
            System.out.println("Error appending to note: " + e.getMessage());
        }
    }
    
    /**
     * Deletes a note file
     */
    private void deleteNote() {
        System.out.println("\n=== DELETE NOTE ===");
        String fileName = selectNoteFile();
        
        if (fileName == null) {
            return;
        }
        
        System.out.print("Are you sure you want to delete '" + fileName + "'? (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();
        
        if (response.equals("y") || response.equals("yes")) {
            String filePath = NOTES_DIRECTORY + File.separator + fileName;
            File file = new File(filePath);
            
            if (file.delete()) {
                System.out.println("Note deleted successfully!");
            } else {
                System.out.println("Error deleting note.");
            }
        } else {
            System.out.println("Delete operation cancelled.");
        }
    }
    
    /**
     * Allows user to select a note file from available options
     */
    private String selectNoteFile() {
        File directory = new File(NOTES_DIRECTORY);
        File[] files = directory.listFiles((dir, name) -> name.endsWith(FILE_EXTENSION));
        
        if (files == null || files.length == 0) {
            System.out.println("No notes found.");
            return null;
        }
        
        System.out.println("Available notes:");
        for (int i = 0; i < files.length; i++) {
            String title = files[i].getName().substring(0, files[i].getName().lastIndexOf('.'));
            System.out.println((i + 1) + ". " + title);
        }
        
        System.out.print("Select note number (1-" + files.length + "): ");
        int choice = getUserChoice();
        
        if (choice < 1 || choice > files.length) {
            System.out.println("Invalid selection!");
            return null;
        }
        
        return files[choice - 1].getName();
    }
    
    /**
     * Sanitizes filename by removing invalid characters
     */
    private String sanitizeFileName(String fileName) {
        return fileName.replaceAll("[^a-zA-Z0-9\\-_\\s]", "").trim().replaceAll("\\s+", "_");
    }
    
    /**
     * Utility method to pause execution
     */
    private void pressEnterToContinue() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
}