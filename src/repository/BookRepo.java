package repository;

import dto.BookDTO;
import model.Author;
import model.Book;
import repository.DatabaseConnector;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookRepo {

    //private final static DatabaseConnector DatabaseConnector = new DatabaseConnector();

    public static ArrayList<Book> getAllBooks() throws SQLException {
        ArrayList<Book> books = new ArrayList<>();
        String sql = "SELECT id,title,isbn,year_published,total_copies,available_copies FROM books";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("isbn"),
                        rs.getInt("year_published"),
                        rs.getInt("total_copies"),
                        rs.getInt("available_copies")));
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


    public static ArrayList<BookDTO> pickByCategory(String cat) {
        ArrayList<BookDTO> books = new ArrayList<>();
        String sql = "SELECT b.id AS id, b.title AS title, b.isbn AS isbn, " +
                "b.available_copies AS available_copies, " +
                " " +
                "cat.name AS category " +
                "FROM books b " +
                "JOIN book_categories c ON b.id = c.book_id " +
                "JOIN categories cat ON c.category_id = cat.id " +
                "JOIN book_authors ba ON b.id = ba.book_id " +
                "JOIN authors a ON ba.author_id = a.id " +
                "WHERE cat.name = ? " +
                "GROUP BY b.id, b.title, b.isbn, b.available_copies, cat.name " +
                "ORDER BY b.title ASC";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cat);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    books.add(new BookDTO(
                            rs.getInt("id"),
                            rs.getString("title"),
                            new ArrayList<>(),
                            new ArrayList<>(),
                            rs.getString("isbn"),
                            rs.getInt("available_copies")
                    ));
                } return books;
            }
        } catch (SQLException e) {
            System.out.println("Fel: " + e.getMessage());
            // optionally rethrow or handle
        }
        return null;
    }
    // Checkpoint
    public static ArrayList<BookDTO> searchByTitle(String title) throws SQLException {
        ArrayList<BookDTO> books = new ArrayList<>();
        String sql = "SELECT\n" +
                "b.id AS id,\n" +
                "b.title AS title,\n" +
                "b.isbn AS isbn,\n" +
                "b.available_copies AS available_copies,\n" +
                "cat.name AS category \n" +
                "FROM books b \n" +
                "JOIN book_categories c ON b.id = c.book_id \n" +
                "JOIN categories cat ON c.category_id = cat.id \n" +
                "JOIN book_authors ba ON b.id = ba.book_id \n" +
                "JOIN authors a ON ba.author_id = a.id \n" +
                "WHERE b.title LIKE ? \n" +
                "GROUP BY b.id, b.title, cat.name \n" +
                "ORDER BY b.title ASC;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()){
             PreparedStatement stmt = conn.prepareStatement(sql);
             stmt.setString(1,"%" + title + "%"); // category comes in as string
             ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                books.add(new BookDTO
                        (rs.getInt("id"),
                        rs.getString("title"),
                        new ArrayList<>(),
                        new ArrayList<>(),
                        rs.getString("isbn"),
                        rs.getInt("available_copies")));
            } return books;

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
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

             stmt.setString(1,cat);
             int rs = stmt.executeUpdate();
             if (rs==1) { conn.commit();
                System.out.println("Borttagen!");
            } else { conn.rollback();
                System.out.println("Ej borttagen!");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }
    public static void addCategory(String cat,String desc) throws SQLException {

        String sql = "INSERT INTO categories (name,description) VALUES (?,?)";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

             stmt.setString(1,cat);
             stmt.setString(2,desc);
             int rs = stmt.executeUpdate();
            if (rs==1) { conn.commit();
                System.out.println("Inlagd!");
            } else { conn.rollback();
                System.out.println("Ej inlagd!");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }
    public static void changeCategory(String book,String category) throws SQLException {

        String sql = "UPDATE book_categories " +
                "SET category_id = (SELECT id FROM categories WHERE = ?)" +
                "WHERE book_id = (SELECT id FROM books WHERE title = ?)";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

             stmt.setString(1,category);
             stmt.setString(2,book);
             int rs = stmt.executeUpdate();
             if (rs==1) { conn.commit();
                System.out.println("Ny kategori för boken!");
            } else { conn.rollback();
                System.out.println("Kunde inte lägga till!");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }

    public static void deleteByTitle(String title) throws SQLException {

        String sql = "DELETE FROM books WHERE title = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            conn.setAutoCommit(false);

        stmt.setString(1,title);
            int rs = stmt.executeUpdate();
            if (rs==1) { conn.commit(); // checks if it actually got deleted
                System.out.println("Bok: "+title+" blev raderad!");
            } else {conn.rollback();}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }

    public static ArrayList<BookDTO> getAllBookDTOs() throws SQLException {
        ArrayList<BookDTO> books = new ArrayList<>();
        String sql = "SELECT b.id AS id,b.title AS title," +
                "(SELECT CONCAT(first_name,' ',last_name) FROM authors WHERE id = a.author_id) AS name, " +
                "(SELECT name FROM categories WHERE id = c.category_id) AS categories " +
                "b.isbn AS isbn, b.available_copies AS available_copies " +
                "FROM books b " +
                "JOIN book_categories c ON b.id=c.book_id " +
                "JOIN book_authors a ON b.id=a.book_id " +
                "ORDER BY name ASC";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(new BookDTO
                        (rs.getInt("id"),
                                rs.getString("title"),
                                new ArrayList<>(),
                                new ArrayList<>(),
                                rs.getString("isbn"),
                                rs.getInt("available_copies")));
            }
            return books;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
//    public static void addBook(String title, String isbn, String first, String last, String category, int year, int total) throws SQLException {
//        // i can't believe i manually coded this shit
//        String sql = "-- 1) Insert book\n" +
//                "INSERT INTO books (title, isbn, year_published, total_copies, available_copies)\n" +
//                " VALUES (?, ?, ?, ?, ?);\n" +
//                "-- 2) capture new book id\n" +
//                " SET @book_id = LAST_INSERT_ID();\n" +
//                "-- 3) link book to category (category name bound as ?)\n" +
//                " INSERT INTO book_categories (book_id, category_id)\n" +
//                " VALUES (@book_id, (SELECT id FROM categories WHERE name = ?));\n" +
//                "-- 4) ensure author exists (bind first_name, last_name twice: once for insert-check, once for id lookup)\n" +
//                " INSERT INTO authors (first_name, last_name)\n" +
//                " SELECT ?, ?\n" + //6,7
//                " FROM DUAL\n" +
//                " WHERE NOT EXISTS (\n" +
//                " SELECT 1 FROM authors WHERE first_name = ? AND last_name = ?\n" + //8,9
//                ");\n" +
//                "-- 5) get author id\n" +
//                " SET @author_id =\n" +
//                " (SELECT id FROM authors WHERE first_name = ? AND last_name = ? LIMIT 1);\n" + //10,11
//                "-- 6) link book and author\n" +
//                " INSERT INTO book_authors (book_id, author_id) \n" +
//                " VALUES (@book_id, @author_id);\n";
//        // try with resources
//        try (Connection conn = DatabaseConnector.getConnection();
//        PreparedStatement stmt = conn.prepareStatement(sql)) {
//            conn.setAutoCommit(false);
//            // BIG OPERATION
//        stmt.setString(1,title);
//        stmt.setString(2,isbn);
//        stmt.setInt(3,year);
//        stmt.setInt(4,total);
//        stmt.setInt(5,total); // for the junction table
//        stmt.setString(6,category); // inserting into authors table
//        stmt.setString(7,first); //  no exception handling if author already exists
//        stmt.setString(8,last); // get the id of the author we used as param
//        stmt.setString(9,first);
//        stmt.setString(10,last);
//        stmt.setString(11,first);
//        stmt.setString(12,last);
//            int rs = stmt.executeUpdate();
//            if (rs==1) { conn.commit(); // checks if it actually got put in
//                System.out.println("Bok: "+title+" blev inlagd");
//            } else {conn.rollback();}
//
//        } catch (SQLException e) {
//            System.out.println("Fel: "+e.getMessage());
//        }
//    } OLD VERSION

    // NEW VERSION
    public static void addBook(String title, String isbn, String first, String last, String category, int year, int total) throws SQLException {
        String insertBookSql = "INSERT INTO books (title, isbn, year_published, total_copies, available_copies) VALUES (?, ?, ?, ?, ?)";
        String getCategoryIdSql = "SELECT id FROM categories WHERE name = ? LIMIT 1";
        String insertBookCategorySql = "INSERT INTO book_categories (book_id, category_id) VALUES (?, ?)";
        String insertAuthorIfNotExistsSql = "INSERT INTO authors (first_name, last_name) " +
                "SELECT ?, ? FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM authors WHERE first_name = ? AND last_name = ?)";
        String getAuthorIdSql = "SELECT id FROM authors WHERE first_name = ? AND last_name = ? LIMIT 1";
        String insertBookAuthorSql = "INSERT INTO book_authors (book_id, author_id) VALUES (?, ?)";

        try (Connection conn = DatabaseConnector.getConnection()) {
            conn.setAutoCommit(false);
            try {
                // 1) insert book
                try (PreparedStatement ps = conn.prepareStatement(insertBookSql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, title);
                    ps.setString(2, isbn);
                    ps.setInt(3, year);
                    ps.setInt(4, total);
                    ps.setInt(5, total);
                    if (ps.executeUpdate() != 1) throw new SQLException("Failed to insert book");
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) throw new SQLException("Failed to get book id");
                        int bookId = keys.getInt(1);

                        // 2) get category id
                        int categoryId;
                        try (PreparedStatement psCat = conn.prepareStatement(getCategoryIdSql)) {
                            psCat.setString(1, category);
                            try (ResultSet rsCat = psCat.executeQuery()) {
                                if (!rsCat.next()) throw new SQLException("Category not found: " + category);
                                categoryId = rsCat.getInt("id");
                            }
                        }

                        // 3) insert book_categories
                        try (PreparedStatement psBc = conn.prepareStatement(insertBookCategorySql)) {
                            psBc.setInt(1, bookId);
                            psBc.setInt(2, categoryId);
                            if (psBc.executeUpdate() != 1) throw new SQLException("Failed to link book to category");
                        }

                        // 4) ensure author exists
                        try (PreparedStatement psAuthorIns = conn.prepareStatement(insertAuthorIfNotExistsSql)) {
                            psAuthorIns.setString(1, first);
                            psAuthorIns.setString(2, last);
                            psAuthorIns.setString(3, first);
                            psAuthorIns.setString(4, last);
                            psAuthorIns.executeUpdate();
                        }

                        // 5) get author id
                        int authorId;
                        try (PreparedStatement psGetAuthor = conn.prepareStatement(getAuthorIdSql)) {
                            psGetAuthor.setString(1, first);
                            psGetAuthor.setString(2, last);
                            try (ResultSet rsA = psGetAuthor.executeQuery()) {
                                if (!rsA.next()) throw new SQLException("Failed to get author id");
                                authorId = rsA.getInt("id");
                            }
                        }

                        // 6) link book and author
                        try (PreparedStatement psBa = conn.prepareStatement(insertBookAuthorSql)) {
                            psBa.setInt(1, bookId);
                            psBa.setInt(2, authorId);
                            if (psBa.executeUpdate() != 1) throw new SQLException("Failed to link book and author");
                        }
                    }
                }

                conn.commit();
                System.out.println("Bok: " + title + " blev inlagd");
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }


    public static ArrayList<BookDTO> getAvailableBookDTOs() throws SQLException {
        ArrayList<BookDTO> books = new ArrayList<>();
        String sql = "SELECT b.id AS id, b.title AS title," +
                " GROUP_CONCAT(DISTINCT CONCAT(a.first_name, ' ', a.last_name) SEPARATOR ', ') AS authors," +
                " GROUP_CONCAT(DISTINCT cat.name SEPARATOR ', ') AS categories," +
                " b.isbn AS isbn, b.available_copies AS available_copies" +
                " FROM books b" +
                " LEFT JOIN book_authors ba ON b.id = ba.book_id" +
                " LEFT JOIN authors a ON ba.author_id = a.id" +
                " LEFT JOIN book_categories bc ON b.id = bc.book_id" +
                " LEFT JOIN categories cat ON bc.category_id = cat.id" +
                " WHERE b.available_copies > 0" +
                " GROUP BY b.id, b.title, b.isbn, b.available_copies" +
                " ORDER BY title ASC;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(new BookDTO
                        (rs.getInt("id"),
                        rs.getString("title"),
                        new ArrayList<>(), // list of authors
                        new ArrayList<>(), // list of categories
                        rs.getString("isbn"),
                        rs.getInt("available_copies")));
            }
            return books;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }

}

