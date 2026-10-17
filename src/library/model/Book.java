package library.model;

import java.util.Objects;

public class Book {
    private final String id;
    private final String title;
    private final String author;
    private boolean available;

    public Book(String id, String title, String author) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Book ID cannot be blank");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Book title cannot be blank");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be blank");
        }

        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void markBorrowed() {
        if (!available) {
            throw new IllegalStateException("Book is already borrowed");
        }
        available = false;
    }

    public void markReturned() {
        if (available) {
            throw new IllegalStateException("Book is already available");
        }
        available = true;
    }

    @Override
    public String toString() {
        return id + " - " + title + " by " + author
                + " (Available: " + available + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Book other)) {
            return false;
        }
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}