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

    public static boolean createMember(String first, String last, String email, String pass) throws SQLException {
        String sql = "INSERT INTO members (first_name,last_name,email,membership_date,password) " +
                "VALUES (?,?,?,CURRENT_DATE(),?);";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {
                conn.setAutoCommit(false);

            stmt.setString(1, first);
            stmt.setString(2, last);
            stmt.setString(3, email);
            stmt.setString(4, pass);

            int rows = stmt.executeUpdate();
            if (rows == 1) { conn.commit();
                System.out.println("Ny konto skapad!");
                return true;
            } else { conn.rollback();
                System.out.println("Kontot kunde inte skapas...");
                return false;
            }
        } catch (SQLException e) {
            // optional: attempt rollback if connection still open
            System.out.println("Fel: " + e.getMessage());
        }
        return false;
    }


    public static ArrayList<MemberDTO> getActiveMembers() throws SQLException {
        ArrayList<MemberDTO> members = new ArrayList<>();
        String sql = "SELECT first_name,last_name,email,membership_type " +
                    "FROM members WHERE status = 'active'";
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
        String sql = "DELETE FROM members WHERE email = ?;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

             stmt.setString(1,email);
            int rs = stmt.executeUpdate();
            if (rs==1) { conn.commit();
                System.out.println("Medlem raderad!");
            } else { conn.rollback();
                System.out.println("Ingen raderad");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }

    //make an endpoint for veryifying
    public static Member verifyMemberEmail(String email) throws SQLException {

        String sql = "SELECT id,email,membership_type,status,password " +
                    "FROM members WHERE email = ? AND status = 'active'";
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
    public static Member verifyMemberPass(String email,String pass) throws SQLException {

        String sql = "SELECT id,email,membership_type,status,password " +
                    "FROM members WHERE email = ? AND password = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection()) {
             PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,email);
            stmt.setString(2,pass);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) { // if param gets a result
                return new Member(rs.getInt("id"), rs.getString("email"), rs.getString("membership_type"), rs.getString("status"), rs.getString("password"));
            } else {return null;}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }

    public static Member checkMember(int id) throws SQLException {

        String sql = "SELECT id,first_name,last_name,email,password,membership_type,membership_date,status FROM members WHERE id = ?;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) { // if param gets a result
                return new Member(rs.getInt("id"), rs.getString("first_name"), rs.getString("last_name"), rs.getString("email"), rs.getDate("membership_date"), rs.getString("membership_type"), rs.getString("status"), rs.getString("password"));
            } else {return null;}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
    public static void changeMemberName(int id,String n,String l) throws SQLException {

        String sql = "UPDATE members SET first_name=?, last_name=? WHERE id = ?;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            conn.setAutoCommit(false);

            stmt.setString(1,n);
            stmt.setString(2,l);
            stmt.setInt(3,id);
            int rs = stmt.executeUpdate();
            if (rs==1) { conn.commit();     // if param gets a result
                System.out.println("Namn uppdaterat!");
            } else { conn.rollback();
                System.out.println("Namnet kunde inte bli uppdaterat...");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }
    public static void changeMemberEmail(int id,String n) throws SQLException {

        String sql = "UPDATE members SET email=? WHERE id = ?;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

            stmt.setString(1,n);
            stmt.setInt(2,id);
            int rs = stmt.executeUpdate();
            if (rs==1) { conn.commit();
                System.out.println("Email uppdaterat!");
            } else { conn.rollback();
                System.out.println("Emailet kunde inte bli uppdaterat...");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }
    public static void changeMemberPass(int id,String n) throws SQLException {

        String sql = "UPDATE members SET password=? WHERE id = ?;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

            stmt.setString(1,n);
            stmt.setInt(2,id);
            int rs = stmt.executeUpdate();
            if (rs==1) { conn.commit();
                System.out.println("Lösenord uppdaterat!");
            } else { conn.rollback();
                System.out.println("Lösenordet kunde inte bli uppdaterat...");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }
    public static void changeMemberType(int id,String n) throws SQLException {

        String sql = "UPDATE members SET membership_type=? WHERE id = ?;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

            stmt.setString(1,n);
            stmt.setInt(2,id);
            int rs = stmt.executeUpdate();
            if (rs==1) { conn.commit();
                System.out.println("Din kontotyp är uppdaterat!");
            } else { conn.rollback();
                System.out.println("Din kontotyp kunde inte bli uppdaterat...");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }
    public static void changeMemberStatus(int id,String n) throws SQLException {

        String sql = "UPDATE members SET status=? WHERE id = ?;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

            stmt.setString(1,n);
            stmt.setInt(2,id);
            int rs = stmt.executeUpdate();
            if (rs==1) { conn.commit();
                System.out.println("Ditt status blev ändrad!");
            } else { conn.rollback();
                System.out.println("Ditt status är sitt vanliga");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }
}
