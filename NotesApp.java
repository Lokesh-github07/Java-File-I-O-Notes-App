import java.io.*;
import java.util.Scanner;

public class NotesApp {

    private static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== NOTES APP =====");
            System.out.println("1. Write a Note");
            System.out.println("2. View Notes");
            System.out.println("3. Clear All Notes");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int option = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (option) {
                case 1:
                    writeNote(sc);
                    break;

                case 2:
                    readNotes();
                    break;

                case 3:
                    clearNotes();
                    break;

                case 4:
                    System.out.println("Exiting Notes App...");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // Write note to file
    private static void writeNote(Scanner sc) {
        try {
            System.out.print("Enter your note: ");
            String note = sc.nextLine();

            FileWriter fw = new FileWriter(FILE_NAME, true); // append mode
            fw.write(note + "\n");
            fw.close();

            System.out.println("Note saved successfully!");

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    // Read notes from file
    private static void readNotes() {
        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                System.out.println("No notes found!");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            System.out.println("\n------ Your Notes ------");
            while ((line = br.readLine()) != null) {
                System.out.println("- " + line);
            }
            br.close();

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Clear all notes
    private static void clearNotes() {
        try {
            FileWriter fw = new FileWriter(FILE_NAME); // overwrite
            fw.write("");
            fw.close();
            System.out.println("All notes cleared!");

        } catch (IOException e) {
            System.out.println("Error clearing notes: " + e.getMessage());
        }
    }
}
