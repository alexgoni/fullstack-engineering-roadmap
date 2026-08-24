package stage01.part01.day04;

public class InvalidStateDemo {
    public static void main(String[] args) {
        Book book = new Book("Clean Code", "Robert C. Martin");

        book.rent();
        book.rent();
    }
}
