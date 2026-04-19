package repository;

import model.Admin;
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

        String sql = "SELECT id,first_name,last_name,email,password,admin_type FROM admins WHERE id = ?";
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
            stmt.setString(1,email);
            ResultSet rs = stmt.executeQuery();
            if (rs.rowDeleted()) { // if param gets a result
                System.out.println("Admin raderad!");
            } else {System.out.println("Inget raderat! Skrev du in rätt?");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }

    //make an endpoint for veryifying
    public static Admin verifyAdminEmail(String email) throws SQLException {

        String sql = "SELECT id, email, password FROM admins WHERE email = ?";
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
    public static Admin verifyAdminPass(String pass) throws SQLException {

        String sql = "SELECT id, email, password FROM admins WHERE password = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             stmt.setString(1,pass);
             ResultSet rs = stmt.executeQuery();
            if (rs.next()) { // if param gets a result
                return new Admin(rs.getInt("id"), rs.getString("email"), rs.getString("password"), rs.getString("admin_type"));
            } else {return null;}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
}
