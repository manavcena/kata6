package software.ulpgc.katas;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqliteBookRepository implements BookRepository {
    private final String jdbcUrl;

    public SqliteBookRepository(String dbPath) {
        this.jdbcUrl = "jdbc:sqlite:" + dbPath;
    }

    @Override
    public List<Book> findAll() {
        String sql = "SELECT id, title, author FROM books";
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
            throw new RuntimeException("Error leyendo libros desde SQLite (" + jdbcUrl + ")", e);
        }
    }
}
