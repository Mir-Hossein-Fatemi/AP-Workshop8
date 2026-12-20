import java.io.Serializable;
import java.util.ArrayList;

public class Notebook implements Serializable {
    private static final long serialVersionUID = 1L;

    private ArrayList<Note> notes = new ArrayList<>();

    public boolean titleExists(String title) {
        for (Note note : notes) {
            if (note.getTitle().equalsIgnoreCase(title)) {
                return true;
            }
        }

        return false;
    }

    public void addNote(Note note) {
        notes.add(note);
    }

    public void removeNote(int index) {
        notes.remove(index);
    }

    public ArrayList<Note> getNotes() {
        return notes;
    }
}