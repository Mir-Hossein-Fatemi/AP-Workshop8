import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Notebook notebook = new Notebook();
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
                    System.out.println("Remove note will be added later.");
                    break;

                case "3":
                    System.out.println("Show notes will be added later.");
                    break;

                case "4":
                    System.out.println("Export note will be added later.");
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

        while (true) {
            String line = scanner.nextLine();

            if (line.equals("/back")) {
                System.out.println("Note cancelled.");
                return;
            }

            if (line.equals("#")) {
                break;
            }

            if (content.length() > 0) {
                content.append("\n");
            }

            content.append(line);
        }

        if (content.toString().trim().isEmpty()) {
            System.out.println("Note cannot be empty.");
            return;
        }

        Note note = new Note(title, content.toString());
        notebook.addNote(note);

        System.out.println("Note added successfully.");
    }
}