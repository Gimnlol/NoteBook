package notes;

import java.util.Arrays;
import java.util.List;
import notes.model.Note;
import notes.model.Notebook;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Шаг 1: Базовая модель заметок ===");

        Notebook notebook1 = new Notebook(1, "Java Learning", "Notes about Java programming");
        Notebook notebook2 = new Notebook(2, "Web Development", "HTML, CSS, JavaScript notes");

        System.out.println("Notebooks:");
        System.out.println(notebook1);
        System.out.println(notebook2);

        List<String> tags1 = Arrays.asList("java", "oop", "theory");
        List<String> tags2 = Arrays.asList("java", "collections", "list");
        Note note1 = new Note(1, "OOP Principles", "1", "2025-01-15 10:30", tags1);
        Note note2 = new Note(2, "2025-01-15 10:30", "2", "2025-01-16 14:20", tags2);

        System.out.println("Note:");
        System.out.println(note1);
        System.out.println(note2);
    }
}