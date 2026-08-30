package stage01.part01.day09;

public class BookStatusDemo {
    public static void main(String[] args) {
        BookWithStatus book = new BookWithStatus("Clean Code");

        System.out.println("title = " + book.getTitle());
        System.out.println("status = " + book.getStatus());

        book.rent();

        System.out.println("status after rent = " + book.getStatus());
    }
}
