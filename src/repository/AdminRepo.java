package repository;

import model.Admin;
import repository.DatabaseConnector;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminRepo {

    public static ArrayList<Admin> getAllAdmins() throws SQLException {
        ArrayList<Admin> admins = new ArrayList<>();
        String sql = "SELECT * FROM admins";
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
    } // this endpoint is meant to be coupled with the other
    public static Admin verifyAdminPass(String pass) throws SQLException {

        String sql = "SELECT id, email, password FROM admins WHERE password = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             stmt.setString(1,pass); // whichever the email is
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
