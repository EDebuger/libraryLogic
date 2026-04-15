import java.sql.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class Loan {

    private static int id;
    private static int bookId;
    private static int memberId;
    private static String loanDate;
    private static String dueDate;
    private static String returnDate;
    private static String status;

    // constructor without id and returnDate
    public Loan(int id, int bookId, int memberId, String loanDate, String dueDate, String status) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.status = status;
    }

    public enum loanStatus { ACTIVE, RETURNED, OVERDUE} // constant variables
    public enum memberStatus { ACTIVE, SUSPENDED, EXPIRED} // can be accessed by dotnotation

    public static void main(String[] args) {

    }
    // database connection
    class DatabaseConnector {
        private static final String URL  = "jdbc:mysql://localhost:3306/bibliotek";
        private static final String USER = "root";
        private static final String PASS = "password";

        // Statisk metod — anropas direkt på klassen utan att skapa ett objekt
        public static Connection getConnection() throws SQLException {
            return DriverManager.getConnection(URL, USER, PASS);
        }
    }

    // returns loans that are active
    public static ArrayList<Loan> getActiveLoans() throws SQLException{
            ArrayList<Loan> activeLoans = new ArrayList<>();
        String sql = "SELECT * FROM loans WHERE status = 'active'";
        try (Connection conn = Main.DatabaseConnector.getConnection();
             Statement stmt  = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next()) {
                activeLoans.add(new Loan(rs.getInt("id"),
                        rs.getInt("book_id"),
                        rs.getInt("member_id"),
                        rs.getString("loan_date"),
                        rs.getString("due_date"),
                        rs.getString("status")));
            }
        }
        return activeLoans;
    }

    // insert what you intend to loan
    public static int createLoan(int bookId, int memberId) throws SQLException{

        String sql = "INSERT INTO loans (book_id, member_id, loan_date, due_date, status)\n" +
                "VALUES (?, ?, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 14 DAY), 'active');"; // return date is 14 days from loan date
        try (Connection conn = Main.DatabaseConnector.getConnection();
             PreparedStatement stmt  = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) { // the AI PK gets returned
            stmt.setInt(1,bookId);
            stmt.setInt(2,memberId);
            stmt.executeUpdate();
            ResultSet generatedKey = stmt.getGeneratedKeys();

            if(generatedKey.next()) {
                return generatedKey.getInt(1);
            }
        }
        return -1;
    }

    // return what you loaned
    public static void returnLoan(int loanId) throws SQLException{

        String sql = "UPDATE loans\n" +
                "SET return_date = CURDATE(), status = 'returned'\n" +
                "WHERE id = ?;"; // sets return date and status
        try (Connection conn = Main.DatabaseConnector.getConnection();
             PreparedStatement stmt  = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) { // the AI PK gets returned
            stmt.setInt(1, loanId);
            stmt.executeUpdate();


        }
    }

    // return what you loaned
    public static void deleteLoan(int loanId) throws SQLException{

        String sql = "DELETE FROM loans WHERE id = ?;"; // simpply deletes the row
        try (Connection conn = Main.DatabaseConnector.getConnection();
             PreparedStatement stmt  = conn.prepareStatement(sql)) {
            stmt.setInt(1, loanId);
            if(isActiveLoan(loanId)) {stmt.executeUpdate();}
            // the loan can't be deleted if it isn't even finished yet
            else {System.out.println("Går ej, den är fortfarande akitv");}

        }
    }

    // checks if it's active
    public static boolean isActiveLoan(int loanId) throws SQLException{

        String sql = "SELECT id FROM loans WHERE return_date IS NOT NULL AND id = ?"; // checks with two conditions
        try (Connection conn = Main.DatabaseConnector.getConnection();
             PreparedStatement stmt  = conn.prepareStatement(sql)) { // single parameter
            stmt.setInt(1, loanId);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {
                return true; // if condition fulfilled, returns true
            }


        }
        return false;
    }


}
