package playground.java.records;

public record BookInfo(String title, int price) {
    public BookInfo {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException();
        }

        if (price < 0) {
            throw new IllegalArgumentException();
        }
    }
}
