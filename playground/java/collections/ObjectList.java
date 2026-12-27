package playground.java.collections;

import projects.bookrental.Book;
import projects.bookrental.BookStatus;

import java.util.ArrayList;
import java.util.List;

public class ObjectList {
    static void main() {
        List<Book> books = new ArrayList<>();

        books.add(new Book("Clean Code"));
        books.add(new Book("Effective Java"));
        books.add(new Book("Head First Java"));

        books.get(1).rent();

        int sum = 0;
        for (Book book : books) {
            System.out.println(book.getTitle() + " " + book.getStatus());

            if (book.getStatus() == BookStatus.AVAILABLE) {
                sum += 1;
            }
        }

        System.out.println(sum);
    }
}
