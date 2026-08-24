package stage01.part01.day04;

public class Book {
    private String title;
    private String author;
    private boolean rented;

    public Book(String title, String author) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }

        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("author must not be blank");
        }

        this.title = title;
        this.author = author;
        this.rented = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isRented() {
        return rented;
    }

    public void rent() {
        if (rented) {
            throw new IllegalStateException("book is already rented");
        }

        rented = true;
    }

    public void returnBook() {
        if (!rented) {
            throw new IllegalStateException("book is not rented");
        }

        rented = false;
    }
}
