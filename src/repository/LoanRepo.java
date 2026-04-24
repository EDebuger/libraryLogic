package repository;

import dto.LoanDTO;
import model.Loan;
import repository.DatabaseConnector;

import java.sql.*;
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
        String sql = "SELECT l.id AS loan_id,l.book_id AS book_id, l.due_Date AS due_date, l.loan_date AS loan_date, l.member_Id AS member_id, b.title AS title FROM loans l JOIN books b ON l.book_Id=b.id WHERE loanStatus = 'active'";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
            while (rs.next()) {
                loans.add(new LoanDTO(rs.getInt("loan_id"),rs.getInt("book_id"), rs.getInt("member_id"), rs.getDate("loan_date"), rs.getDate("due_date"), rs.getString("title")));
            }
            return loans;   } else{System.out.println("Inga aktiva lån");}
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
    public static ArrayList<LoanDTO> getMyActiveLoans(int id) throws SQLException {
        ArrayList<LoanDTO> loans = new ArrayList<>(); // joining tables
        String sql = "SELECT l.id AS loan_id,l.book_id AS book_id, l.due_date AS due_date, " +
                "l.loan_date AS loan_date, l.member_Id AS member_id, b.title AS title " +
                "FROM loans l JOIN books b ON l.book_Id=b.id " +
                "WHERE l.loanStatus = 'active' AND l.member_id = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1,id);
             ResultSet rs = stmt.executeQuery();
             if (rs.next()) {
            while (rs.next()) {
                loans.add(new LoanDTO(
                        rs.getInt("loan_id"),
                        rs.getInt("book_id"),
                        rs.getInt("member_id"),
                        rs.getDate("loan_date"),
                        rs.getDate("due_date"),
                        rs.getString("title")));
            }return loans;
             } else {System.out.println("Inga aktiva lån");}

        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }
    public static ArrayList<LoanDTO> getMyOldLoans(int id) throws SQLException {
        ArrayList<LoanDTO> loans = new ArrayList<>(); // joining tables
        String sql = "SELECT l.id AS loan_id,l.book_id AS book_id, l.due_date AS due_date," +
                " l.loan_date AS loan_date, l.member_Id AS member_id, b.title AS title " +
                "FROM loans l JOIN books b ON l.book_Id=b.id " +
                "WHERE l.loanStatus != 'active' AND l.member_id = ?";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1,id);
             ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                loans.add(new LoanDTO(
                        rs.getInt("loan_id"),
                        rs.getInt("book_id"),
                        rs.getInt("member_id"),
                        rs.getDate("loan_date"),
                        rs.getDate("due_date"),
                        rs.getString("title")));
            }
            return loans;
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return null;
    }


//    public static boolean makeLoan(int id,int c) throws SQLException {
//
//        String sql = "INSERT INTO loans (book_id, member_id, loan_date, loan_due, return_date, loanStatus) \n" +
//                "VALUES (?, ?, CURRENT_DATE(), DATE_ADD(CURRENT_DATE(), INTERVAL 30 DAY), NULL, 'active');\n" +
//                "UPDATE books \n" +
//                "SET available_copies = available_copies - 1 \n" +
//                "WHERE id = ?;\n";
//        // try with resources
//        try (Connection conn = DatabaseConnector.getConnection();
//             PreparedStatement stmt = conn.prepareStatement(sql)) {
//                conn.setAutoCommit(false);
//
//            stmt.setInt(1,c);
//            stmt.setInt(2,id);//member
//            stmt.setInt(3,c);//book of choice
//             int rs = stmt.executeUpdate();
//            if (rs==1) { conn.commit();
//            return true;
//            } else {conn.rollback(); return false;}
//        } catch (SQLException e) {
//            System.out.println("Fel: "+e.getMessage());
//        }
//        return false;
//    } OLD VERSION

    // NEW VERSION
    public static boolean makeLoan(int memberId, int bookId) throws SQLException {
        String selectSql = "SELECT available_copies FROM books WHERE id = ? FOR UPDATE";
        String insertLoanSql = "INSERT INTO loans (book_id, member_id, loan_date, due_date, return_date, loanStatus) " +
                "VALUES (?, ?, CURRENT_DATE(), DATE_ADD(CURRENT_DATE(), INTERVAL 30 DAY), NULL, 'active')";
        String updateBookSql = "UPDATE books SET available_copies = available_copies - 1 WHERE id = ?";

        try (Connection conn = DatabaseConnector.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement selectStmt = conn.prepareStatement(selectSql)) {
                selectStmt.setInt(1, bookId);
                try (ResultSet rs = selectStmt.executeQuery()) {
                    if (!rs.next()) {
                        conn.rollback();
                        return false; // book not found
                    }
                    int available = rs.getInt("available_copies");
                    if (available <= 0) {
                        conn.rollback();
                        return false; // no copies available
                    }
                }
            }

            try (PreparedStatement insertStmt = conn.prepareStatement(insertLoanSql);
                 PreparedStatement updateStmt = conn.prepareStatement(updateBookSql)) {

                insertStmt.setInt(1, bookId);
                insertStmt.setInt(2, memberId);
                int inserted = insertStmt.executeUpdate();
                if (inserted != 1) {
                    conn.rollback();
                    return false;
                }

                updateStmt.setInt(1, bookId);
                int updated = updateStmt.executeUpdate();
                if (updated != 1) {
                    conn.rollback();
                    return false;
                }

                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }


    public static boolean extendLoan(int id) throws SQLException {

        String sql = "UPDATE loans\n" +
                "SET due_date = due_date + INTERVAL 30 DAY\n" +
                "WHERE id = ?;\n";
        // try with resources
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);

            stmt.setInt(1,id);
             int rs = stmt.executeUpdate();
            if (rs==1) { conn.commit(); // transaction for sensitive opertions
            return true;
            } else {conn.rollback();} // everything gets done or nothing does
        } catch (SQLException e) {
            System.out.println("Fel: "+e.getMessage());
        }
        return false;
    }
//    public static boolean returnLoan(int id) throws SQLException {
//
//        String sql = "SELECT book_id INTO @book_id FROM loans\n" +
//                "WHERE id = ? AND loanStatus = 'active'\n" +
//                "FOR UPDATE;\n" +
//                "UPDATE loans \n" +
//                "SET return_date = CURRENT_DATE(), loanStatus = 'returned'\n" +
//                "WHERE id = ? AND loanStatus = 'active';\n" +
//                "UPDATE books SET available_copies = available_copies + 1\n" +
//                "WHERE id = @book_id;\n";
//        // try with resources
//        try (Connection conn = DatabaseConnector.getConnection();
//             PreparedStatement stmt = conn.prepareStatement(sql)) {
//                conn.setAutoCommit(false);
//
//            stmt.setInt(1,id);
//            stmt.setInt(2,id);//loan_id
//             int rs = stmt.executeUpdate();
//            if (rs==1) { conn.commit();
//            return true;
//            } else {conn.rollback();}
//        } catch (SQLException e) {
//            System.out.println("Fel: "+e.getMessage());
//        }
//        return false;
//    }
    // suggested by AI, still not flawless
public static boolean returnLoan(int loanId) throws SQLException {
    String selectSql = "SELECT book_id FROM loans WHERE id = ? AND loanStatus = 'active' FOR UPDATE";
    String updateLoanSql = "UPDATE loans SET return_date = CURRENT_DATE(), loanStatus = 'returned' WHERE id = ? AND loanStatus = 'active'";
    String updateBookSql = "UPDATE books SET available_copies = available_copies + 1 WHERE id = ?";

    try (Connection conn = DatabaseConnector.getConnection()) {
        conn.setAutoCommit(false);
        try (PreparedStatement selectStmt = conn.prepareStatement(selectSql)) {
            selectStmt.setInt(1, loanId);
            try (ResultSet rs = selectStmt.executeQuery()) {
                if (!rs.next()) {
                    conn.rollback();
                    return false; // no active loan found
                }
                int bookId = rs.getInt("book_id");

                try (PreparedStatement updateLoanStmt = conn.prepareStatement(updateLoanSql)) {
                    updateLoanStmt.setInt(1, loanId);
                    int updatedLoans = updateLoanStmt.executeUpdate();
                    if (updatedLoans != 1) {
                        conn.rollback();
                        return false;
                    }
                }
                // tries again
                try (PreparedStatement updateBookStmt = conn.prepareStatement(updateBookSql)) {
                    updateBookStmt.setInt(1, bookId);
                    int updatedBooks = updateBookStmt.executeUpdate();
                    if (updatedBooks != 1) {
                        conn.rollback();
                        return false;
                    }
                }

                conn.commit();
                return true;
            }
        } catch (SQLException e) {
            conn.rollback();
            System.out.println("Fel: " + e.getMessage());
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }
}

}
