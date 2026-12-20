import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Notebook notebook;

        try {
            notebook = NotebookStorage.load();
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.out.println("Could not load notes: " + e.getMessage());
            scanner.close();
            return;
        }

        String choice;

        do {
            System.out.println("\n--- Notebook ---");
            System.out.println("1. Add note");
            System.out.println("2. Remove note");
            System.out.println("3. Show notes");
            System.out.println("4. Export note");
            System.out.println("0. Exit");

            System.out.print("Choose an option: ");
            choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addNote(scanner, notebook);
                    break;

                case "2":
                    removeNote(scanner, notebook);
                    break;

                case "3":
                    showNotes(scanner, notebook);
                    break;

                case "4":
                    exportNote(scanner, notebook);
                    break;

                case "0":
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (!choice.equals("0"));

        scanner.close();
    }

    public static void addNote(Scanner scanner, Notebook notebook) {
        System.out.print("Enter title (0 to go back): ");
        String title = scanner.nextLine().trim();

        if (title.equals("0")) {
            return;
        }

        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        if (notebook.titleExists(title)) {
            System.out.println("A note with this title already exists.");
            return;
        }

        System.out.println("Write your note.");
        System.out.println("Enter # on a new line to finish.");
        System.out.println("Enter /back on a new line to cancel.");

        StringBuilder content = new StringBuilder();
        boolean firstLine = true;

        while (true) {
            String line = scanner.nextLine();

            if (line.equals("/back")) {
                System.out.println("Note cancelled.");
                return;
            }

            if (line.equals("#")) {
                break;
            }

            if (!firstLine) {
                content.append("\n");
            }

            content.append(line);
            firstLine = false;
        }

        if (content.toString().trim().isEmpty()) {
            System.out.println("Note cannot be empty.");
            return;
        }

        Note note = new Note(title, content.toString());
        notebook.addNote(note);

        try {
            NotebookStorage.save(notebook);
            System.out.println("Note added successfully.");
        } catch (IOException e) {
            System.out.println("Could not save note: " + e.getMessage());
        }
    }

    public static void removeNote(Scanner scanner, Notebook notebook) {
        if (notebook.getNotes().isEmpty()) {
            System.out.println("There are no notes.");
            return;
        }

        System.out.println("\n--- Notes ---");

        for (int i = 0; i < notebook.getNotes().size(); i++) {
            Note note = notebook.getNotes().get(i);

            System.out.println(
                    (i + 1) + ". " + note.getTitle()
                            + " - " + note.getCreationDate()
            );
        }

        System.out.print("Choose a note to remove (0 to go back): ");
        String input = scanner.nextLine();

        try {
            int number = Integer.parseInt(input);

            if (number == 0) {
                return;
            }

            if (number < 1 || number > notebook.getNotes().size()) {
                System.out.println("Invalid note number.");
                return;
            }

            notebook.removeNote(number - 1);

            try {
                NotebookStorage.save(notebook);
                System.out.println("Note removed successfully.");
            } catch (IOException e) {
                System.out.println("Could not save changes: " + e.getMessage());
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    public static void showNotes(Scanner scanner, Notebook notebook) {
        if (notebook.getNotes().isEmpty()) {
            System.out.println("There are no notes.");
            return;
        }

        System.out.println("\n--- Notes ---");

        for (int i = 0; i < notebook.getNotes().size(); i++) {
            Note note = notebook.getNotes().get(i);

            System.out.println(
                    (i + 1) + ". " + note.getTitle()
                            + " - " + note.getCreationDate()
            );
        }

        System.out.print("Choose a note (0 to go back): ");
        String input = scanner.nextLine();

        try {
            int number = Integer.parseInt(input);

            if (number == 0) {
                return;
            }

            if (number < 1 || number > notebook.getNotes().size()) {
                System.out.println("Invalid note number.");
                return;
            }

            Note selectedNote = notebook.getNotes().get(number - 1);

            System.out.println("\n--- " + selectedNote.getTitle() + " ---");
            System.out.println(selectedNote.getContent());

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    public static void exportNote(Scanner scanner, Notebook notebook) {
        if (notebook.getNotes().isEmpty()) {
            System.out.println("There are no notes.");
            return;
        }

        System.out.println("\n--- Notes ---");

        for (int i = 0; i < notebook.getNotes().size(); i++) {
            Note note = notebook.getNotes().get(i);

            System.out.println(
                    (i + 1) + ". " + note.getTitle()
                            + " - " + note.getCreationDate()
            );
        }

        System.out.print("Choose a note to export (0 to go back): ");
        String input = scanner.nextLine();

        try {
            int number = Integer.parseInt(input);

            if (number == 0) {
                return;
            }

            if (number < 1 || number > notebook.getNotes().size()) {
                System.out.println("Invalid note number.");
                return;
            }

            Note selectedNote = notebook.getNotes().get(number - 1);
            String title = selectedNote.getTitle();

            if (title.matches(".*[\\\\/:*?\"<>|].*")) {
                System.out.println("This title is not valid for a file name.");
                return;
            }

            File folder = new File("export");

            if (!folder.exists() && !folder.mkdirs()) {
                System.out.println("Could not create export folder.");
                return;
            }

            File file = new File(folder, title + ".txt");

            try (OutputStreamWriter writer = new OutputStreamWriter(
                    new FileOutputStream(file), StandardCharsets.UTF_8)) {
                writer.write(selectedNote.getContent());
                System.out.println("Note exported to: " + file.getPath());
            } catch (IOException e) {
                System.out.println("Could not export note: " + e.getMessage());
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}