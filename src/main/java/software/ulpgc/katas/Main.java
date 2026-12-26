package software.ulpgc.katas;

public class Main {
    public static void main(String[] args) {
        BookRepository sqliteRepo = new SqliteBookRepository("data/kata6.db");
        BookRepository memoryRepo = new InMemoryBookRepository();

        System.out.println("SQLite:  " + new BookService(sqliteRepo).getSummary());
        System.out.println("Memoria: " + new BookService(memoryRepo).getSummary());
    }
}
