package playground.java.records;

import java.util.List;

public record Library(List<String> books) {
    public Library {
        books = List.copyOf(books);
    }
}
