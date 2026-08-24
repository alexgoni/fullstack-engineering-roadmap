package stage01.part01.day04;

public class EncapsulationDemo {
    public static void main(String[] args) {
        Book book = new Book("Clean Code", "Robert C. Martin");

        System.out.println("title = " + book.getTitle());
        System.out.println("author = " + book.getAuthor());
        System.out.println("rented = " + book.isRented());

        book.rent();
        System.out.println("rented after rent = " + book.isRented());

        book.returnBook();
        System.out.println("rented after return = " + book.isRented());
    }
}
