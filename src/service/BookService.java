package service;

import dto.BookDTO;
import model.Book;
import repository.BookRepo;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookService {
   public static List<Book> allBooks;

   static Scanner scan = new Scanner(System.in);

    public static Book findByTitle(String search) throws SQLException {

        allBooks = BookRepo.getAllBooks();
        for(Book book : allBooks) {
            if(book.getTitle() == search) {return book;}
        }
        return null; // if nothing matches
    }

    public static void deleteByTitle() {

        System.out.println("Skriv titeln:"); String search = scan.next().trim(); // takes one word
        try {
            BookRepo.deleteByTitle(search);} catch (SQLException e) {
            throw new RuntimeException(e);
        } // if succesfull
            System.out.println("Returnerar...");
    }

    public static void addBook() {
        System.out.println("Var väldigt exakt...");

        System.out.println("Titel:"); String title = scan.next().trim();
        System.out.println("ISBN:"); String isbn = scan.next().trim();
        while (!Validator.isValidISBN(isbn)) { // 'while' instead of 'if' in case they keep screwing up
            System.out.println("Ogiltig input! Sätt in en rikitg ISBN:"); isbn = scan.next();}
        System.out.println("Författare förnamn:"); String first = scan.next().trim();
        System.out.println("Författare efternamn:"); String last = scan.next().trim();
        System.out.println("Kategori:"); String category = scan.next();
        System.out.println("Året publiserat:"); int year = scan.nextInt();
        System.out.println("Totala kopior:"); int total = scan.nextInt();
        System.out.println("Processerar...");

        try {
            BookRepo.addBook(title,isbn,first,last,category,year,total); }
        catch (SQLException e) {throw new RuntimeException(e);}
        finally {System.out.println("Skickade begäran...");}
    }

    public static ArrayList<String> categoryList() throws SQLException {

        return BookRepo.getCategories();
    }

    public static void addCategory(String cat, String desc) throws SQLException {
        BookRepo.addCategory(cat,desc);
    }
    public static void removeCategory(String cat) throws SQLException {
        BookRepo.removeCategory(cat);
    }
    public static void changeCategory() throws SQLException {
        System.out.println("Vilken bok vill du ändra för?"); String book = scan.next().trim();
        System.out.println("Till vilken kategori?"); String category = scan.next().trim();
        BookRepo.changeCategory(book,category);
    }

    public static void displayBooksByCategory() throws SQLException {
        ArrayList<String> cats = BookRepo.getCategories();
        for (String cat : cats) {for(int i=0;i<cats.toArray().length;i++)
        { System.out.println(i+". "+cat);}} // lists all of them off

        System.out.println("Välj:"); String category = scan.next().trim();
        while (!BookRepo.categoryExist(category)) {
            System.out.println("Skriv om på nytt:"); category = scan.next().trim();
        }
        ArrayList<BookDTO> books = BookRepo.pickByCategory(category);
        if(books == null) { // matches it and checks off
            for (BookDTO book : books) {
                System.out.println(book.getTitle()+" av "+book.getAuthorName()+": "+book.areAvailable());}
        }
    }


//    public abstract class Category { i don't really know how to do abstract classes yet
//
//        public static void display() {
//
//        }
//
//        public class Ficiton extends Category {
//
//        }
//    }

}
