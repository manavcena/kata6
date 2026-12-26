CREATE TABLE IF NOT EXISTS books (
                                     id INTEGER PRIMARY KEY,
                                     title TEXT NOT NULL,
                                     author TEXT NOT NULL
);

INSERT INTO books (id, title, author) VALUES
                                          (1, 'Clean Code', 'Robert C. Martin'),
                                          (2, 'Designing Data-Intensive Applications', 'Martin Kleppmann'),
                                          (3, 'Refactoring', 'Martin Fowler');