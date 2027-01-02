package projects.bookrental;

import java.util.UUID;

public record BookSummary(UUID id, String title, BookStatus status) {
}
