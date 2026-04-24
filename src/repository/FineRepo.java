package repository;

import dto.FineDTO;
import dto.LoanDTO;
import model.Fine;
import repository.DatabaseConnector;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FineRepo {

    public static ArrayList<Fine> activeFines() {
        ArrayList<Fine> fines = new ArrayList<>();
        String sql = "SELECT id,loan_id,amount,issued_date,paid_date,status FROM fines WHERE status = 'pending'";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
            while (rs.next()) {
                fines.add(new Fine(rs.getInt("id"), rs.getInt("loan_id"), rs.getBigDecimal("amount"), rs.getDate("issued_date"), rs.getDate("paid_date"), rs.getString("status")));
            }   return fines;
            } else {System.out.println("Inget hämtades...");}
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }

    public static void removeFine(int id) {

        String sql = "DELETE FROM fines WHERE id = ?;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

             stmt.setInt(1,id);
             int row = stmt.executeUpdate();
            if (row==1) { conn.commit();
                System.out.println("Boten blev raderad!");
            } else { conn.rollback();
                System.out.println("Inget raderat!");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
    }

    public static ArrayList<FineDTO> myFines(int id) {
        ArrayList<FineDTO> fines = new ArrayList<>();
        String sql = "SELECT f.id AS id, l.id AS loan_id, f.amount AS amount, " +
                "f.issued_date AS issued_date, f.paid_date AS paid_date, f.status AS status, " +
                "(SELECT title FROM books WHERE id = l.book_id) AS title, m.id AS member_id " +
                "FROM fines f JOIN loans l ON f.loan_id=l.id JOIN members m ON l.member_id=m.id WHERE m.id = ?;";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             stmt.setInt(1,id);
             ResultSet rs = stmt.executeQuery();

             if (rs.next()) {
            while (rs.next()) {
                fines.add(new FineDTO(rs.getInt("id"),
                        rs.getInt("loan_id"),
                        rs.getBigDecimal("amount"),
                        rs.getDate("issued_date"),
                        rs.getDate("paid_date"),
                        rs.getString("status"),
                        rs.getString("title"),
                        rs.getInt("member_id")));
            }
            return fines;} else {System.out.println("Inga böter hittades");}
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
}
