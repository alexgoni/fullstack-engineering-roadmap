package playground.java.records;

import java.util.ArrayList;
import java.util.List;

public class RecordDemo {
    static void main() {
        List<String> books = new ArrayList<>();

        books.add("Clean Code");

        Library library = new Library(books);

        books.add("Effective Java");

        System.out.println(library.books());
    }
}
