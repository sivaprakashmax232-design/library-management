package repository;

import model.Book;
import java.util.*;

public class BookRepository {
    private final Map<String, Book> books = new HashMap<>();

    public Optional<Book> findById(String id) { return Optional.ofNullable(books.get(id)); }
    public List<Book> findAll() { return new ArrayList<>(books.values()); }

    public void save(Book book) { books.put(book.getId(), book); }
    public boolean deleteById(String id) { return books.remove(id) != null; }

    public List<Book> searchByTitle(String titlePart) {
        String q = titlePart.toLowerCase();
        List<Book> res = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(q)) res.add(b);
        }
        return res;
    }
}
