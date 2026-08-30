package stage01.part01.day09;

public class BookWithStatus {
    private String title;
    private BookStatus status;

    public BookWithStatus(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }

        this.title = title;
        this.status = BookStatus.AVAILABLE;
    }

    public String getTitle() {
        return title;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void rent() {
        if (status != BookStatus.AVAILABLE) {
            throw new IllegalStateException("book is not available");
        }

        status = BookStatus.RENTED;
    }

    public void markLost() {
        if (status == BookStatus.RENTED) {
            throw new IllegalStateException("rented book cannot be marked lost");
        }

        status = BookStatus.LOST;
    }
}
