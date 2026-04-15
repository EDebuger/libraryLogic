package repository;

import model.Member;
import repository.DatabaseConnector;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
}
