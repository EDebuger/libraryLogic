import java.sql.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        //firstTen(); // shows first ten from DB
        //System.out.println(Book.toString(bookEX)); // prints attributes
        //firstTen(); // annorlunda denna gången
        //System.out.println(Book.toString(Book.findBookByTitle("Golden Dark of Fire")));// works
        // all math methods work
        //System.out.println(Calulator.add(20,30));
        //System.out.println(Calulator.multiply(20,30));
        //System.out.println(Calulator.max(20,30));
        //System.out.println(Calulator.isEven(20));
        //System.out.println(Calulator.isEven(30));
        //System.out.println(Calculator.describeNumber(3));

        Product p1 = new Product("toothbrush",100.0,20);
        Product p2 = new Product("board",10.0,200);
        Product p3 = new Product("wheel",300.0,90);
        //Product.printProduct(p1); // Why does p3
        //Product.printProduct(p1); // get printed out
        //Product.printProduct(p1); // every time!

        String[] words = {"bibliotek", "bok", "lån", "medlem", "författare"};
        //Book.findWord(words, "lån"); works

       // System.out.println(Formatter.formatPrice(10.00));
        //System.out.println(Formatter.formatPrice(p1.price));

        System.out.println(TextUtils.clean(" hello world "));

    }
       public static Book bookEX = new Book(23,"Jons","921848791",2011,43); //just an example

class DatabaseConnector {
    private static final String URL  = "jdbc:mysql://localhost:3306/bibliotek";
    private static final String USER = "root";
    private static final String PASS = "password";

    // Statisk metod — anropas direkt på klassen utan att skapa ett objekt
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

public static List<String> findAll() throws SQLException {
    List<String> books = new ArrayList<>();
    String sql = "SELECT * FROM books";

    // DatabaseConnector.getConnection() anropas direkt — ingen instans behövs
    try (Connection conn = DatabaseConnector.getConnection();
         Statement stmt  = conn.createStatement();
         ResultSet rs    = stmt.executeQuery(sql)) {

        while (rs.next()) {
            books.add(rs.getString("title") + " av " + rs.getString("author"));
        }
    }
    return books;
}

public static void firstTen() throws SQLException {
    ArrayList<Book> books = new ArrayList<>();
    String sql = "SELECT id,title,isbn,year_published, available_copies FROM books LIMIT 10";

    // DatabaseConnector.getConnection() anropas direkt — ingen instans behövs
    try (Connection conn = DatabaseConnector.getConnection();
         Statement stmt  = conn.createStatement();
         ResultSet rs    = stmt.executeQuery(sql)) {

        while (rs.next()) {
            //books.add(rs.getInt("id") + rs.getString("title") + rs.getString("isbn") + rs.getInt("year_published"));
            //System.out.println("[" + rs.getInt("id") + ", " + rs.getString("title") + ", " + rs.getString("isbn") + ", " + rs.getInt("year_published") + "]" + "");
            if (rs.getInt("year_published")>2000) {
                Book temp = new Book( //får nya värden varje gång
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("isbn"),
                        rs.getInt("year_published"),
                        rs.getInt("available_copies")
                );
                books.add(temp);
                System.out.println(Book.toString(temp));
            }

        }
    }
}


    public static class Book {
        private static int id;
        private static String title;
        private static String isbn;
        private static int yearPublished;
        private static int availableCopies;

        public Book(int id,String title,String isbn,int yearPublished,int availableCopies) {
            this.id=id; // ett vanligt objekt om kan användas utanför klassen
            this.title=title;
            this.isbn=isbn;
            this.yearPublished=yearPublished;
            this.availableCopies=availableCopies;
        }

        public static Book findBookByTitle(String title)throws SQLException{
            try {Connection conn = DatabaseConnector.getConnection();
            String sql = "Select * FROM books WHERE title = ?"; // pick by title
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, title); // 1 cause it's the first paramter | although only parameter
            ResultSet rs = ps.executeQuery(); // recieves db data

                if(rs.next()) {
                    return new Book(rs.getInt("id"),rs.getString("title"),rs.getString("isbn"),rs.getInt("year_published"),rs.getInt("available_copies"));
                } else {return null;}

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        public static ArrayList<Book> getAvailableBooks()throws SQLException{
            try {Connection conn = DatabaseConnector.getConnection();
            String sql = "Select * FROM books WHERE available_copies > 0"; // the ones more than 0
            Statement sm = conn.createStatement();
            ResultSet rs = sm.executeQuery(sql); // recieves db data

                ArrayList<Book> books = new ArrayList<>();
                while(rs.next()) {
                    Book book = new Book(rs.getInt("id"),rs.getString("title"),rs.getString("isbn"),rs.getInt("year_published"),rs.getInt("available_copies"));
                   books.add(book); //pushes in each
                } return books; //returns when all have been added

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }


        public static String toString(Book book) { // uses attributes and conconates them
            // with 'book' imported, 'this' will point to that object
         return  "["+String.valueOf(book.id)+"] "+book.title+" ("+String.valueOf(book.yearPublished)+")"+" - Tillgängliga: "+String.valueOf(book.availableCopies);
        }
        public static void getId(Book book) {
            int newId = 10;
            book.id = newId;
        }
        public static void getTitle(Book book) {
            String newTitle = "new title";
            book.title = newTitle;
        }
        public static void setAvailableCopies(Book book) {
            int newCopies = 100;
            book.availableCopies = newCopies;
        }
        public static void findWord(String[] words, String target) {
            boolean confirm = false;
            for(String word : words) { // iterates through array
                if(target.equals(word)) { // checks string values
                    confirm = true;
                    System.out.println(target);
                } // if never true, send below
            } if(confirm == false) {System.out.println("Ordet hittades inte");}
        }
    }


    public static class Calculator{

    public static int add(int a, int b) {
        return a+b;
        }
    public static int multiply(int a, int b) {
        return a*b;
        }
    public static int max(int a, int b) {
        return (a>b) ? a : b; // returns a if true
        // alternatively use Math.max(a,b)
        }
    public static boolean isEven(int n) {
        return (n%2 == 0) ? true : false;

        }
    public static String describeNumber(int n) {
    if(isEven(n) == true) {
        return n + " är ett jämnt tal";
    } else {return n + " är ett udda tal";}
    }
    }
    public static class Product {

    private static String name;
    private static double price;
    private static int stock;

    public Product(String name, double price, int stock) {
        this.name=name;
        this.price=price;
        this.stock=stock;
    }

        public static String toString(Product product) { // uses attributes and conconates them
            // with 'book' imported, 'this' will point to that object
            return  "[ ("+String.valueOf(product.name)+") ("+product.price+") ("+String.valueOf(product.stock)+")"+" ]";
        }
        public static void printProduct(Product p) {
        System.out.println(toString(p));
        }
    }

    public static class Formatter {

    public static String formatPrice(double price) {
        return String.format("%.2f",price) + " kr"; // "%.2f" means 2 decimals in this case
    }
    }
    public static class TextUtils { // manipulating text

    public static String capitalize(String text) { // capitlaises first
       String output = text.substring(0,1).toUpperCase() + text.substring(1);
       return output; // sends it capitalised
    }
    public static String trim(String text) {
       String output = text.trim(); // removes spaces
       return output; //sends it with unneccesary spaces removed
    }
    public static String clean(String text) {
       String output = trim(text); // removes spaces
       String output2 = capitalize(output); // both methods work together
       return output2; // output is the combined work
    }
    }
}
