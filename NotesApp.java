import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NotesApp {
    private static final String FILE_NAME = "notes.txt";
    private static final Scanner sc = new Scanner(System.in);

    // Append a single note to the file
    private static void addNote() {
        System.out.println("Enter your note (single line).");
        System.out.print("> ");
        String note = sc.nextLine().trim();

        if (note.isEmpty()) {
            System.out.println("Empty note not saved.");
            return;
        }

        try (FileWriter writer = new FileWriter(FILE_NAME, true)) { // append mode
            writer.write(note + System.lineSeparator());
            System.out.println("Note added.");
        } catch (IOException e) {
            System.out.println("Error while writing note: " + e.getMessage());
        }
    }

    // Read all notes from file and return as a list of strings
    private static List<String> readAllNotes() {
        List<String> notes = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                notes.add(line);
            }
        } catch (FileNotFoundException e) {
            // File may not exist yet — return empty list
        } catch (IOException e) {
            System.out.println("Error while reading notes: " + e.getMessage());
        }
        return notes;
    }

    // Display notes with index numbers
    private static void displayNotes() {
        List<String> notes = readAllNotes();
        if (notes.isEmpty()) {
            System.out.println("No notes found.");
            return;
        }
        System.out.println("\nYour Notes:");
        for (int i = 0; i < notes.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, notes.get(i));
        }
    }

    // Delete a note by its displayed 1-based index
    private static void deleteNote() {
        List<String> notes = readAllNotes();
        if (notes.isEmpty()) {
            System.out.println("No notes to delete.");
            return;
        }

        displayNotes();
        System.out.print("Enter the note number to delete (or 0 to cancel): ");
        int idx;
        try {
            idx = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Cancelled.");
            return;
        }

        if (idx == 0) {
            System.out.println("Cancelled.");
            return;
        }

        if (idx < 1 || idx > notes.size()) {
            System.out.println("Invalid note number.");
            return;
        }

        // Remove and rewrite file
        notes.remove(idx - 1);
        rewriteNotesFile(notes);
        System.out.println("Note deleted.");
    }

    // Clear all notes (overwrite file with empty content)
    private static void clearAllNotes() {
        System.out.print("Are you sure you want to delete all notes? (yes/no): ");
        String ans = sc.nextLine().trim().toLowerCase();
        if (!ans.equals("yes")) {
            System.out.println("Cancelled.");
            return;
        }
        rewriteNotesFile(new ArrayList<>());
        System.out.println("All notes cleared.");
    }

    // Helper: rewrite the notes.txt file with given list (overwrite)
    private static void rewriteNotesFile(List<String> notes) {
        try (FileWriter writer = new FileWriter(FILE_NAME, false)) { // overwrite mode
            for (String n : notes) {
                writer.write(n + System.lineSeparator());
            }
        } catch (IOException e) {
            System.out.println("Error while updating notes: " + e.getMessage());
        }
    }

    // Main menu loop
    public static void main(String[] args) {
        int choice = 0; // initialize before use
        do {
            System.out.println("\n=== Notes App ===");
            System.out.println("1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Delete a Note");
            System.out.println("4. Clear All Notes");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String input = sc.nextLine().trim();
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addNote();
                    break;
                case 2:
                    displayNotes();
                    break;
                case 3:
                    deleteNote();
                    break;
                case 4:
                    clearAllNotes();
                    break;
                case 5:
                    System.out.println("Exiting Notes App. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
