package repository;

import dto.BookDTO;
import model.Book;
import repository.DatabaseConnector;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookRepo {

    public static ArrayList<Book> getAllBooks() throws SQLException {
        ArrayList<Book> books = new ArrayList<>();
        String sql = "SELECT id,titel,isbn,year_published,total_copies,available_copies FROM books";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(new Book(rs.getInt("id"), rs.getString("title"), rs.getString("isbn"),rs.getInt("year_published"), rs.getInt("total_copies"), rs.getInt("available_copies")));
            }
            return books;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
    public static ArrayList<String> getCategories() throws SQLException {
        ArrayList<String> cats = new ArrayList<>();
        String sql = "SELECT name FROM categories";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                cats.add(rs.getString("name")); // get a whole list
            }
            return cats;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }


    public static ArrayList<BookDTO> pickByCategory(String cat) throws SQLException {
        ArrayList<BookDTO> books = new ArrayList<>();
        String sql = "SELECT b.id, b.title,\n" +
                "  CONCAT(a.first_name, ' ', a.last_name) AS name,\n" +
                "  cat.name AS category\n" +
                "FROM books b\n" +
                "JOIN book_categories c ON b.id = c.book_id\n" +
                "JOIN categories cat ON c.category_id = cat.id\n" +
                "JOIN book_authors ba ON b.id = ba.book_id\n" +
                "JOIN authors a ON ba.author_id = a.id\n" +
                "WHERE cat.name = ?\n" +
                "ORDER BY b.title ASC;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()){
             PreparedStatement stmt = conn.prepareStatement(sql);
             stmt.setString(1,cat); // category comes in as string
             ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                books.add(new BookDTO(rs.getInt("id"), rs.getString("title"), rs.getString("name"), rs.getString("categories"),rs.getString("isbn"),rs.getInt("available_copies")));
            } else {System.out.println("Ej borttagen!");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    } // Checkpoint
    public static boolean categoryExist(String cat) throws SQLException {

        String sql = "SELECT name FROM categories WHERE name = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()){
             PreparedStatement stmt = conn.prepareStatement(sql);
             stmt.setString(1,cat); // category comes in as string
             ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                System.out.println("Hämtar...!"); return true;
            } else {System.out.println("Finns ej!");} return false;

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return false;
    }

    public static void removeCategory(String cat) throws SQLException {

        String sql = "DELETE FROM categories WHERE name = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()){
             PreparedStatement stmt = conn.prepareStatement(sql);
             stmt.setString(1,cat);
             ResultSet rs = stmt.executeQuery();
            if (rs.rowDeleted()) {
                System.out.println("Borttagen!");
            } else {System.out.println("Ej borttagen!");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }
    public static void addCategory(String cat,String desc) throws SQLException {

        String sql = "UPDATE categories INSERT INTO (name,description) VALUES (?,?)";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()){
             PreparedStatement stmt = conn.prepareStatement(sql);
             stmt.setString(1,cat);
             stmt.setString(2,desc);
             ResultSet rs = stmt.executeQuery();
            if (rs.rowDeleted()) {
                System.out.println("Inlagd!");
            } else {System.out.println("Ej inlagd!");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }
    public static void changeCategory(String book,String category) throws SQLException {

        String sql = "UPDATE book_categories " +
                "SET category_id = (SELECT id FROM categories WHERE = ?)" +
                "WHERE book_id = (SELECT id FROM books WHERE title = ?)";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()){
             PreparedStatement stmt = conn.prepareStatement(sql);
             stmt.setString(1,category);
             stmt.setString(2,book);
             ResultSet rs = stmt.executeQuery();
            if (rs.rowUpdated()) { // was it changed?
                System.out.println("Ny kategori för boken!");
            } else {System.out.println("Kunde inte lägga till!");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }

    public static void deleteByTitle(String title) throws SQLException {

        String sql = "DELETE FROM books WHERE title = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()) {
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1,title);
        ResultSet rs = stmt.executeQuery();
            if (rs.rowDeleted()) { // checks if it actually got deleted
                System.out.println("Bok: "+title+" blev raderad!");
            }

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }

    public static ArrayList<BookDTO> getAllBookDTOs() throws SQLException {
        ArrayList<BookDTO> books = new ArrayList<>();
        String sql = "SELECT b.id,b.title," +
                "(SELECT CONCAT(first_name,' ',last_name) FROM authors WHERE id = a.author_id) AS name, " +
                "(SELECT name FROM categories WHERE id = c.category_id) AS categories" +
                "b.isbn, b.available_copies" +
                "FROM books b " +
                "JOIN book_categories c ON b.id=c.book_id" +
                "JOIN book_authors a ON b.id=a.book_id" +
                "ORDER BY name ASC";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(new BookDTO(rs.getInt("id"), rs.getString("title"), rs.getString("name"), rs.getString("categories"),rs.getString("isbn"),rs.getInt("available_copies")));
            }
            return books;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
    public static void addBook(String title, String isbn, String first, String last, String category, int year, int total) throws SQLException {
        // i can't believe i manually coded this shit
        String sql = "UPDATE books AS b, book_categories AS c, book_authors AS a, authors " +
                "INSERT INTO (b.title,b.isbn,b.year_published,b.total_copies,c.book_id,c.category_id,a.book_id,authors.first_name,authors.last_name,a.author_id) " +
                "VALUES (?,?,?,?,(SELECT LAST_INSERTED_ID() FROM books),(SELECT id FROM categories WHERE name = ?),(SELECT LAST_INSERTED_ID() FROM books),?,?,(SELECT id FROM authors WHERE first_name = ? AND last_name = ?))";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()) {
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1,title);
        stmt.setString(2,isbn);
        stmt.setInt(3,year);
        stmt.setInt(4,total);
        stmt.setString(5,category); // for the junction table
        stmt.setString(6,first); // inserting into authors table
        stmt.setString(7,last); //  no exception handling if author already exists
        stmt.setString(8,first); // get the id of the author we used as param
        stmt.setString(9,last);
        ResultSet rs = stmt.executeQuery();
            if (rs.rowInserted()) { // checks if it actually got put in
                System.out.println("Bok: "+title+" blev inlagd");
            }

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }

    public static ArrayList<BookDTO> getAvailableBookDTOs() throws SQLException {
        ArrayList<BookDTO> books = new ArrayList<>();
        String sql = "SELECT b.id,b.title," +
                "(SELECT CONCAT(first_name,' ',last_name) FROM authors WHERE id = a.author_id) AS name, " +
                "(SELECT name FROM categories WHERE id = c.category_id) AS categories" +
                "b.isbn, b.available_copies" +
                "FROM books b " +
                "JOIN book_categories c ON b.id=c.book_id" +
                "JOIN book_authors a ON b.id=a.book_id" +
                "WHERE b.available_copies > 0 ORDER BY name ASC";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(new BookDTO(rs.getInt("id"), rs.getString("title"), rs.getString("name"), rs.getString("categories"),rs.getString("isbn"),rs.getInt("available_copies")));
            }
            return books;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }

}

