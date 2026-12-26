package software.ulpgc.katas;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SqliteBookRepository implements BookRepository {
    private final String dbPath;
    private final String jdbcUrl;

    public SqliteBookRepository(String dbPath) {
        this.dbPath = dbPath;
        this.jdbcUrl = "jdbc:sqlite:" + dbPath;
    }

    @Override
    public List<Book> findAll() {
        if (!Files.exists(Path.of(dbPath))) {
            throw new IllegalStateException("Database file not found: " + dbPath);
        }

        String sql = "SELECT id, title, author FROM books ORDER BY title DESC";
        List<Book> books = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(jdbcUrl);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author")
                ));
            }
            return books;
        } catch (SQLException e) {
            throw new RuntimeException("Error reading books from SQLite (" + jdbcUrl + ")", e);
        }
    }
}