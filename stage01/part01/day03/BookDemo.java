package stage01.part01.day03;

public class BookDemo {
    public static void main(String[] args) {
        Book book = new Book("Effective Java", "Joshua Bloch");

        System.out.println("title = " + book.getTitle());
        System.out.println("author = " + book.getAuthor());
        System.out.println("rented = " + book.isRented());

        book.rent();
        System.out.println("after rent = " + book.isRented());

        book.returnBook();
        System.out.println("after return = " + book.isRented());
    }
}
