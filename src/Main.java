import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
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
                    System.out.println("Add note selected.");
                    break;

                case "2":
                    System.out.println("Remove note selected.");
                    break;

                case "3":
                    System.out.println("Show notes selected.");
                    break;

                case "4":
                    System.out.println("Export note selected.");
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
}