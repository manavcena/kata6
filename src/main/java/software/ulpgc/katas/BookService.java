package software.ulpgc.katas;

import java.util.List;

public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public String getSummary() {
        List<Book> books = repository.findAll();
        return "Total books: " + books.size() + " -> " + books;
    }
}
