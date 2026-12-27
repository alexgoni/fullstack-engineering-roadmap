package projects.bookrental;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();

        books.add(new Book("Clean Code"));
        books.add(new Book("Effective Java"));
        books.add(new Book("Head First Java"));

        books.get(1).rent();

        int rentedCount = 0;
        System.out.println("Available books:");
        for (Book book : books) {
            if (book.getStatus() == BookStatus.AVAILABLE) {
                System.out.println("- " + book.getTitle());
            } else if (book.getStatus() == BookStatus.RENTED) {
                rentedCount++;
            }
        }
        System.out.println("Rented books: " + rentedCount);
    }
}
