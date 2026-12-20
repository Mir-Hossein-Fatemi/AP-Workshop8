import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class NotebookStorage {
    private static final String FILE_NAME = "notes.dat";

    public static void save(Notebook notebook) throws IOException {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {
            output.writeObject(notebook);
        }
    }

    public static Notebook load() throws IOException, ClassNotFoundException {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new Notebook();
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {
            return (Notebook) input.readObject();
        }
    }
}