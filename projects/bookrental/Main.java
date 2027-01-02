package projects.bookrental;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        BookSummary book1 = library.registerBook("Clean Code");
        BookSummary book2 = library.registerBook("Effective Java");
        library.registerBook("Head First Java");

        library.rentBook(book1.id());
        library.markBookLost(book2.id());

        System.out.println("=== 전체 도서 ===");
        for (BookSummary book : library.getBooks()) {
            System.out.println(book.title() + " - " + book.status());
        }

        System.out.println("\n=== 대여 가능한 도서 ===");
        printAvailableBooks(library);

        System.out.println("\n=== 중복 대여 ===");
        try {
            library.rentBook(book1.id());
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        library.returnBook(book1.id());
        System.out.println("\n=== 반납 후 대여 가능한 도서 ===");
        printAvailableBooks(library);
    }

    private static void printAvailableBooks(Library library) {
        for (BookSummary book : library.getAvailableBooks()) {
            System.out.println(book.title());
        }
    }
}
