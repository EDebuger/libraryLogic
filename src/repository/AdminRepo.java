package repository;

import dto.BookDTO;
import model.Admin;
import model.Book;
import repository.DatabaseConnector;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminRepo {

    public static ArrayList<Admin> getAllAdmins() throws SQLException {
        ArrayList<Admin> admins = new ArrayList<>();
        String sql = "SELECT id,first_name,last_lane,email,password,admin_type FROM admins";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                admins.add(new Admin(rs.getInt("id"), rs.getString("first_name"), rs.getString("last_name"), rs.getString("email"), rs.getString("password"), rs.getString("admin_type")));
            }
            return admins;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
    public static ArrayList<Admin> getAllRegularAdmins() throws SQLException {
        ArrayList<Admin> admins = new ArrayList<>();
        String sql = "SELECT id,first_name,last_lane,email,password,admin_type FROM admins WHERE admin_type = 'regular'";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                admins.add(new Admin(rs.getInt("id"),rs.getString("first_name"), rs.getString("last_name"), rs.getString("email"), rs.getString("password"), rs.getString("admin_type")));
            }
            return admins;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
    // is it better to search by name or email
    public static Admin searchAdmin(String first, String last) throws SQLException {

        String sql = "SELECT id,first_name,last_name,email FROM admins WHERE first_name = ? AND last_name = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1,first);
            stmt.setString(2,last);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) { // if param gets a result
                return new Admin(rs.getInt("id"), rs.getString("first_name"), rs.getString("last_name"), rs.getString("email"), rs.getString("password"), rs.getString("admin_type"));
            } else {return null;}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
    public static Admin checkAdmin(int id) throws SQLException {

        String sql = "SELECT id,first_name,last_name,email,password,admin_type " +
                    "FROM admins WHERE id = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) { // if param gets a result
                return new Admin(rs.getInt("id"), rs.getString("first_name"), rs.getString("last_name"), rs.getString("email"), rs.getString("password"), rs.getString("admin_type"));
            } else {return null;}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }

    public static void deleteAdmin(String email) throws SQLException {

        String sql = "DELETE FROM admins WHERE email = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

            stmt.setString(1,email);
            ResultSet rs = stmt.executeQuery();
            if (rs.rowDeleted()) { conn.commit();
                System.out.println("Admin raderad!");
            } else { conn.rollback();
                System.out.println("Inget raderat! Skrev du in rätt?");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }

    //make an endpoint for veryifying
    public static Admin verifyAdminEmail(String email) throws SQLException {

        String sql = "SELECT id, email, password, admin_type " +
                    "FROM admins WHERE email = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             stmt.setString(1,email); // whichever the email is
             ResultSet rs = stmt.executeQuery();
            if (rs.next()) { // if param gets a result
                return new Admin(rs.getInt("id"), rs.getString("email"), rs.getString("password"), rs.getString("admin_type"));
            } else {return null;}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
    // this endpoint is meant to be coupled with the other
    public static Admin verifyAdminPass(String email,String pass) throws SQLException {

        String sql = "SELECT id, email, password, admin_type " +
                    "FROM admins WHERE email = ? AND password = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             stmt.setString(1,email);
             stmt.setString(2,pass);
             ResultSet rs = stmt.executeQuery();
            if (rs.next()) { // if param gets a result
                return new Admin(rs.getInt("id"), rs.getString("email"), rs.getString("password"), rs.getString("admin_type"));
            } else {return null;}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }


    public static Book searchByTitle(String title) throws SQLException {

        String sql = "SELECT  b.id,b.title,b.year_published,b.total_copies,b.available_copies,\n" +
                    "  GROUP_CONCAT(CONCAT(a.first_name, ' ', a.last_name) SEPARATOR ', ') AS authors,\n" +
                    "  cat.name AS category \n" +
                    "FROM books b\n" +
                    "JOIN book_categories c ON b.id = c.book_id \n" +
                    "JOIN categories cat ON c.category_id = cat.id \n" +
                    "JOIN book_authors ba ON b.id = ba.book_id \n" +
                    "JOIN authors a ON ba.author_id = a.id \n" +
                    "WHERE b.title LIKE %?% \n" +
                    "GROUP BY b.id, b.title, cat.name \n" +
                    "ORDER BY b.title ASC;\n";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()){
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,title); // category comes in as string
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Book(rs.getInt("id"),
                rs.getString("title"),
                rs.getString("authors"),
                rs.getString("category"),
                rs.getString("isbn"),
                rs.getInt("year_published"),
                rs.getInt("total_copies"),
                rs.getInt("available_copies"));
            }

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
    public static void changeTitle(int id,String t) throws SQLException {

        String sql = "UPDATE admins SET title = ? WHERE id = ?;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

            stmt.setString(1,t);
            stmt.setInt(1,id);
            int rs = stmt.executeUpdate();
            if (rs==1) { conn.commit();
                System.out.println("Titel uppdaterad!");
            } else { conn.rollback();
                System.out.println("Inget Uppdaterat! Skrev du in rätt?");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }
    public static void changeIsbn(int id,String i) throws SQLException {

        String sql = "UPDATE admins SET isbn = ? WHERE id = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

            stmt.setString(1,i);
            stmt.setInt(1,id);
            int rs = stmt.executeUpdate();
            if (rs==1) { conn.commit();
                System.out.println("Titel uppdaterad!");
            } else { conn.rollback();
                System.out.println("Inget Uppdaterat! Skrev du in rätt?");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }
    public static void changeYear(int id,int y) throws SQLException {

        String sql = "UPDATE admins SET year = ? WHERE id = ?;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

            stmt.setInt(1,y);
            stmt.setInt(1,id);
            int rs = stmt.executeUpdate();
            if (rs==1) { conn.commit();
                System.out.println("Titel uppdaterad!");
            } else { conn.rollback();
                System.out.println("Inget Uppdaterat! Skrev du in rätt?");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }
}
