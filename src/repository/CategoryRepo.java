package repository;

import model.Category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CategoryRepo {

    public static ArrayList<Category> findByBookId(int bookId) {
        ArrayList<Category> categories = new ArrayList<>();
        String sql = """
                SELECT c.id AS id,c.name AS category
                FROM categories c
                JOIN book_categories bc ON c.id = bc.category_id
                WHERE bc.book_id = ?
                """;

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                categories.add(new Category(
                        rs.getInt("id"),
                        rs.getString("category")
                ));
            } return categories;
        } catch (SQLException e) {
            System.err.println("Fel vid hämtning av authors: "+e.getMessage());
        }
        return null;
    }
}
