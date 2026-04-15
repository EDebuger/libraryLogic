import java.sql.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Member {

    private static int id;
    private static String firstName;
    private static String lastName;
    private static String email;
    private static String phone;
    private static String status;

    // constructor without id
    public Member(String firstName, String lastName, String email, String status) throws Exception{
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.status = status;
    }
    // constructor with id
    public Member(int id,String firstName, String lastName, String email, String status) throws Exception{
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.status = status;
    }

    class DatabaseConnector {
        private static final String URL  = "jdbc:mysql://localhost:3306/bibliotek";
        private static final String USER = "root";
        private static final String PASS = "password";

    // Statisk metod — anropas direkt på klassen utan att skapa ett objekt
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

    /*----------------------------------------------------------*/
    /*---------------------------------MAIN---------------------*/
    public static void main(String[] args) throws Exception {
        //ArrayList<Member> members = getAllMembers(); // new list equals returned list
        //for(Member member : members) { System.out.println(member.id);}
       // iterates through list and prints out id, proud to have come up with this easier view solution|never mind
        //getAllMembers();
        Member newMember = new Member("Noah", "Jess","noah@email.com","expired");
        System.out.println(addMember(newMember));
    }
    /*-----------------------------------------------------------*/
    /*-----------------------------------------------------------*/

    public int getId() {
        return this.id;
    }
    public String getFirstName() {return this.firstName;}
    public String getLastName() {
        return this.lastName;
    }
    public String getEmail() {
        return this.email;
    }
    public String getStatus() {
        return this.status;
    }
    public static void memberDetails(Member member) {
        System.out.println(member.id+","+member.firstName+","+member.lastName+","+member.status);
    }

    public static ArrayList<Member> getAllMembers() throws SQLException {
        ArrayList<Member> members = new ArrayList<>();
        String sql = "SELECT * FROM members";

        // DatabaseConnector.getConnection() anropas direkt — ingen instans behövs
        try { Connection conn = Main.DatabaseConnector.getConnection();
             Statement stmt  = conn.createStatement();
             ResultSet rs    = stmt.executeQuery(sql);

            while (rs.next()) { // get all the members and push them in the list
               Member member = new Member(rs.getInt("id"),rs.getString("first_name"),rs.getString("last_name"),rs.getString("email"),rs.getString("status"));
               members.add(member);
               System.out.println(member.id);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return members;// everything in a list
    }
    public static Member getMemberByEmail(String email) throws SQLException {

        // DatabaseConnector.getConnection() anropas direkt — ingen instans behövs
        Member member = null;
             String sql = "SELECT * FROM members WHERE email = ?";
        try  (Connection conn = Main.DatabaseConnector.getConnection();
              PreparedStatement ps = conn.prepareStatement(sql)) {

             ps.setString(1, email);
             ResultSet rs = ps.executeQuery(sql);

            if (rs.next()) { // if the email is found
                member = new Member(rs.getInt("id"), rs.getString("first_name"), rs.getString("last_name"), rs.getString("email"), rs.getString("status"));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return member;

    }

    public static int addMember(Member member) throws SQLException { // returns id number of latest member
        String sql = "INSERT INTO members (first_name,last_name,email,status) VALUES (?,?,?,?)";
        try (Connection conn = Main.DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {// returns the generated id
            // if attributes are private and called outside the class, use gets
            ps.setString(1, member.getFirstName());
            ps.setString(2, member.getLastName());
            ps.setString(3, member.getEmail());
            ps.setString(4, member.getStatus());
            int affected = ps.executeUpdate(); // use affected to check if update of table happened
            if (affected == 0) throw new SQLException("Insert failed, no rows affected.");
            ResultSet generatedKeys = ps.getGeneratedKeys(); // returns only autogenerated keys|i.e. the ID
            if(generatedKeys.next()) { // if it has been generated
                return generatedKeys.getInt(1); //the generated key from the (1) first column
            }

            return -1; // there is no -1 column
        }
    }
}
