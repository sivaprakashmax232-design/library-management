package model;
import java.util.Objects;

public class Book {
    private final String id;          // e.g., UUID or code
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;

    public Book(String id, String title, String author, int totalCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setTotalCopies(int totalCopies) {
        int diff = totalCopies - this.totalCopies;
        this.totalCopies = totalCopies;
        this.availableCopies += diff;
        if (this.availableCopies < 0) this.availableCopies = 0;
    }

    public void decrementAvailable() {
        if (availableCopies <= 0) throw new IllegalStateException("No copies available");
        availableCopies--;
    }

    public void incrementAvailable() {
        if (availableCopies >= totalCopies) throw new IllegalStateException("Available exceeds total");
        availableCopies++;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return Objects.equals(id, book.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return String.format("Book{id=%s, title=%s, author=%s, total=%d, available=%d}",
                id, title, author, totalCopies, availableCopies);
    }
}
