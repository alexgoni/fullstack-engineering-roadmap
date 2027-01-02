package projects.bookrental;

import java.util.UUID;

public class Book {
    private final UUID id;
    private final String title;
    private BookStatus status;

    public Book(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }

        this.id = UUID.randomUUID();
        this.title = title;
        this.status = BookStatus.AVAILABLE;
    }

    public UUID getId() { return id; }

    public String getTitle() {
        return title;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void rent() {
        if (status != BookStatus.AVAILABLE) {
            throw new IllegalStateException("book is not available");
        }

        status = BookStatus.RENTED;
    }

    public void markLost() {
        if (status == BookStatus.RENTED) {
            throw new IllegalStateException("rented book cannot be marked lost");
        }

        status = BookStatus.LOST;
    }

    public void returnBook() {
        if (status != BookStatus.RENTED) {
            throw new IllegalStateException("only can return rented book");
        }

        status = BookStatus.AVAILABLE;
    }
}
