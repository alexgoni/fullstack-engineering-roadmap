package stage01.part01.day10;

import java.util.ArrayList;
import java.util.List;

public class BookListDemo {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();

        books.add(new Book("Clean Code"));
        books.add(new Book("Effective Java"));
        books.add(new Book("Head First Java"));

        books.get(1).rent();

        for (Book book : books) {
            System.out.println(book.getTitle() + " = " + book.getStatus());
        }

        System.out.println("available books");

        for (Book book : books) {
            if (book.getStatus() == BookStatus.AVAILABLE) {
                System.out.println(book.getTitle());
            }
        }

        int rentedCount = 0;

        for (Book book : books) {
            if (book.getStatus() == BookStatus.RENTED) {
                rentedCount++;
            }
        }

        System.out.println(rentedCount);
    }
}
