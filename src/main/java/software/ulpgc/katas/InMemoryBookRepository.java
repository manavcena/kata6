package software.ulpgc.katas;

import java.util.List;

public class InMemoryBookRepository implements BookRepository {
    @Override
    public List<Book> findAll() {
        return List.of(
                new Book(1, "Clean Code", "Robert C. Martin"),
                new Book(2, "Designing Data-Intensive Applications", "Martin Kleppmann"),
                new Book(3, "Refactoring", "Martin Fowler")
        );
    }
}
