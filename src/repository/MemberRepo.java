package repository;

import dto.MemberDTO;
import model.Admin;
import model.Member;
import repository.DatabaseConnector;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberRepo {

    public static ArrayList<Member> getAllMembers() throws SQLException {
        ArrayList<Member> members = new ArrayList<>();
        String sql = "SELECT * FROM members";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                members.add(new Member(rs.getInt("id"), rs.getString("first_name"), rs.getString("last_name"), rs.getString("email"), rs.getDate("membership_date"), rs.getString("membership_type"), rs.getString("active"), rs.getString("password")));
            }
            return members;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }

    public static ArrayList<MemberDTO> getActiveMembers() throws SQLException {
        ArrayList<MemberDTO> members = new ArrayList<>();
        String sql = "SELECT first_name,last_name,email,membership_type FROM members WHERE status = active";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                members.add(new MemberDTO(rs.getString("first_name"), rs.getString("last_name"), rs.getString("email"), rs.getString("membership_type")));
            }
            return members;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }

    public static void removeActiveMember(String email) throws SQLException {
        ArrayList<MemberDTO> members = new ArrayList<>();
        String sql = "DELETE FROM members WHERE email = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()) {
             PreparedStatement stmt = conn.prepareStatement(sql);
             stmt.setString(1,email);
             ResultSet rs = stmt.executeQuery();
            if (rs.rowDeleted()) {
                System.out.println("Medlem raderad!");
            } else {System.out.println("Ingen raderad");}
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }

    //make an endpoint for veryifying
    public static Member verifyMemberEmail(String email) throws SQLException {

        String sql = "SELECT id,email,membership_type,status password FROM members WHERE email = ? AND status = 'active'";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()) {
             PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,email); // whichever the email is
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) { // if param gets a result
                return new Member(rs.getInt("id"), rs.getString("email"), rs.getString("membership_type"), rs.getString("status"), rs.getString("password"));
            } else {return null;}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
    // this endpoint is meant to be coupled with the other
    public static Member verifyMemberPass(String pass) throws SQLException {

        String sql = "SELECT id,email,membership_type,status,password FROM members WHERE password = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()) {
             PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,pass);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) { // if param gets a result
                return new Member(rs.getInt("id"), rs.getString("email"), rs.getString("membership_type"), rs.getString("status"), rs.getString("password"));
            } else {return null;}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
}
