package service;

import model.Book;
import repository.BookRepo;

import java.sql.SQLException;
import java.util.List;

public class BookService {
   public static List<Book> allBooks;

    {
        try { // bring over
            allBooks = BookRepo.getAllBooks();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static Book findByTitle(String search) {

        for(Book book : allBooks) {
            if(book.getTitle() == search) {return book;}
        }
        return null; // if nothing matches
    }
}
