package repository;

import dto.LoanDTO;
import model.Loan;
import repository.DatabaseConnector;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LoanRepo {

    public static ArrayList<Loan> getAllLoans() throws SQLException {
        ArrayList<Loan> loans = new ArrayList<>();
        String sql = "SELECT * FROM loans";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                loans.add(new Loan(rs.getInt("id"), rs.getInt("book_id"), rs.getInt("member_id"), rs.getDate("loan_date"), rs.getDate("due_date"), rs.getDate("return_date"), rs.getString("loan_status")));
            }
            return loans;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
    public static ArrayList<LoanDTO> getActiveLoans() throws SQLException {
        ArrayList<LoanDTO> loans = new ArrayList<>(); // joining tables
        String sql = "SELECT l.bookid, l.dueDate, l.memberId, b.title FROM loans l JOIN books b ON l.bookId=b.id WHERE loanStatus = active";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                loans.add(new LoanDTO(rs.getInt("book_id"), rs.getInt("member_id"), rs.getDate("loan_date"), rs.getDate("due_date"), rs.getString("title")));
            }
            return loans;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
}
