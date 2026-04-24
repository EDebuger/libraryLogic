package repository;

import model.Author;

import java.sql.*;
import java.util.ArrayList;

public class AuthorRepo {

    public static ArrayList<Author> getAuthors() throws SQLException {
        ArrayList<Author> authors = new ArrayList<>();
        String sql = "SELECT id,first_name,last_name FROM authors";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                authors.add(new Author(
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name")));
            }
            return authors;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }

    public static ArrayList<Author> findByBookId(int bookId) {
        ArrayList<Author> authors = new ArrayList<>();
        String sql = """
                SELECT a.id AS id,a.first_name AS firstN,a.last_name AS lastN
                FROM authors a
                JOIN book_authors ba ON a.id = ba.author_id
                WHERE ba.book_id = ?
                """;

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookId);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                authors.add(new Author(
                     rs.getInt("id"),
                     rs.getString("firstN"),
                     rs.getString("lastN")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Fel vid hämtning av authors: "+e.getMessage());
        }
        return authors;
    }
}
