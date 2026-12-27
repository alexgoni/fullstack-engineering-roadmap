package playground.java.collections;

import projects.bookrental.Book;

public class ObjectArray {
    public static void main(String[] args) {
        Book[] books = new Book[3];

        books[0] = new Book("Clean Code");
        books[1] = new Book("Effective Java");
        books[2] = books[0];

        books[2].rent();

        System.out.println(books[0].getStatus());
        System.out.println(books[2].getStatus());
        System.out.println(books[0] == books[2]);
    }
}
