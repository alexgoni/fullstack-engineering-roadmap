package projects.bookrental;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

public class Library {
    private final List<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public BookSummary registerBook(String title) {
        Book book = new Book(title);
        books.add(book);
        return toSummary(book);
    }

    private Book findBookById(UUID id) {
        for (Book book : books) {
            if (book.getId().equals(id)) {
                return book;
            }
        }

        throw new NoSuchElementException("book not found");
    }

    public void rentBook(UUID id) {
        findBookById(id).rent();
    }

    public void returnBook(UUID id) {
        findBookById(id).returnBook();
    }

    public void markBookLost(UUID id) {
        findBookById(id).markLost();
    }

    public List<BookSummary> getBooks() {
        List<BookSummary> result = new ArrayList<>();

        for (Book book : books) {
            result.add(toSummary(book));
        }

        return List.copyOf(result);
    }

    public List<BookSummary> getAvailableBooks() {
        List<BookSummary> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getStatus() == BookStatus.AVAILABLE) {
                result.add(toSummary(book));
            }
        }

        return List.copyOf(result);
    }

    private static BookSummary toSummary(Book book) {
        return new BookSummary(book.getId(), book.getTitle(), book.getStatus());
    }
}
