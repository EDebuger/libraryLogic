package service;

import dto.BookDTO;
import model.Author;
import model.Book;
import repository.AuthorRepo;
import repository.BookRepo;
import repository.CategoryRepo;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookService {
   public static List<Book> allBooks;

   static Scanner scan = new Scanner(System.in);

    public static void findByTitle(String search) throws SQLException {

        ArrayList<BookDTO> books = BookRepo.searchByTitle(search);
        if(books != null) { // matches it and checks off
            if (!books.isEmpty()) {
            for (BookDTO book : books) {
                book.setAuthorName(AuthorRepo.findByBookId(book.getId())); // gives an arraylist of authors
                book.setCategoryName(CategoryRepo.findByBookId(book.getId())); // same thing but for categories
                System.out.println(book.getTitle()+" av "+book.getAuthorName()+": "+"Tillgängliga - "+book.areAvailable());}
            System.out.println("");
        } else {System.out.println("Inga resultat");} }
    }

    public static void deleteByTitle() {

        System.out.println("Skriv titeln:"); String search = scan.nextLine().trim(); // takes one word
        try {
            BookRepo.deleteByTitle(search);} catch (SQLException e) {
            throw new RuntimeException(e);
        } // if succesfull
            System.out.println("Returnerar...");
    }

    public static void addBook() {
        System.out.println("Var väldigt exakt...");

        System.out.println("Titel:"); String title = scan.nextLine().trim();

        System.out.println("ISBN:"); String isbn = scan.nextLine().trim();
        while (!Validator.isValidISBN(isbn)) { // 'while' instead of 'if' in case they keep screwing up
            System.out.println("Ogiltig input! Sätt in en rikitg ISBN:"); isbn = scan.next();}

        System.out.println("Författare förnamn:"); String first = scan.nextLine().trim();
        System.out.println("Författare efternamn:"); String last = scan.nextLine().trim();
        System.out.println("Kategori:"); String category = scan.nextLine().trim();

        System.out.println("Året publiserat:"); String y = scan.nextLine();
        System.out.println("Totala kopior:"); String t = scan.nextLine();
        int year = Integer.parseInt(y);
        int total = Integer.parseInt(t);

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

//    public static void displayBooksByCategory() throws SQLException {
//        ArrayList<String> cats = BookRepo.getCategories(); int i=0; ArrayList<String> arr = new ArrayList<>();
//        for (String cat : cats) { //for(int i=0;i<cats.toArray().length;i++)
//        i++; arr.add(cat); System.out.println(i+". "+cat);} // lists all of them off
//
//        System.out.println("Välj genom nummer:"); int pick = scan.nextInt(); String category = arr.get(pick-1);
//        boolean val = BookRepo.categoryExist(category);
//        while (!val) {
//            System.out.println("Skriv om på nytt:"); pick = scan.nextInt(); category = arr.get(pick-1);
//        }
//        ArrayList<BookDTO> books = null;
//        if(val) {books = BookRepo.pickByCategory(category);}
//
//        if(books != null) { // matches it and checks off
//            for (BookDTO book : books) {
//                System.out.println(book.getTitle()+" av "+book.getAuthorName()+": "+"Tillgängliga - "+book.areAvailable());}
//        }
//    }
    public static void displayBooksByCategory() throws SQLException { //testing ground
        ArrayList<String> cats = BookRepo.getCategories(); int i=0; ArrayList<String> arr = new ArrayList<>();
        for (String cat : cats) { //for(int i=0;i<cats.toArray().length;i++)
        i++; arr.add(cat); System.out.println(i+". "+cat);} // lists all of them off

        System.out.println("Välj genom nummer:"); int pick = scan.nextInt(); String category = arr.get(pick-1);
        boolean val = BookRepo.categoryExist(category);
        while (!val) {
            System.out.println("Skriv om på nytt:"); pick = scan.nextInt(); category = arr.get(pick-1);
        }
        ArrayList<BookDTO> books = null;
        if(val) {books = BookRepo.pickByCategory(category);}

        if(books != null) { // matches it and checks off
            for (BookDTO book : books) {
                book.setAuthorName(AuthorRepo.findByBookId(book.getId())); // gives an arraylist of authors
                System.out.println(book.getTitle()+" av "+book.getAuthorName()+": "+"Tillgängliga - "+book.areAvailable());}
        }
    }

    public static void showAllBooks() throws SQLException {

        ArrayList<BookDTO>  allBooks = BookRepo.getAllBookDTOs();
        if (allBooks != null) { // it means we got a list back
            for (BookDTO book: allBooks) {
                book.setAuthorName(AuthorRepo.findByBookId(book.getId())); // gives an arraylist of authors
                System.out.println(book.getTitle()+" av "+book.getAuthorName()+" | "+book.getCategory()+": "+"Tillgängliga - "+book.areAvailable()); // displays all | for now the data is not manipulated
            }
        } else {System.out.println("Fick inga böcker :(");}
    }

    public static void availableBookDTOs() throws SQLException {

        ArrayList<BookDTO>  availableBooks = BookRepo.getAvailableBookDTOs();
        if (availableBooks != null) { // it means we got a list back
            for (BookDTO book: availableBooks) {
                book.setAuthorName(AuthorRepo.findByBookId(book.getId())); // gives an arraylist of authors
                System.out.println(book.getId()+"] "+book.getTitle()+" av "+book.getAuthorName()+" | "+book.getCategory()+": "+"Tillgängliga - "+book.areAvailable());
                System.out.println("");
            }
        } else {System.out.println("Fick inga böcker ");}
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
