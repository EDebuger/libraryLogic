package dto;

import model.Author;
import model.Category;

import java.util.ArrayList;
import java.util.List;

public class BookDTO {

    private int id;
    private String title;
    private ArrayList<String> authorName;
    private ArrayList<String> category;
    private String isbn;
    private int available;

    public BookDTO(int id, String title, ArrayList<String> authorName, ArrayList<String> category, String isbn, int available) {
        this.id = id;
        this.title = title;
        this.authorName = authorName;
        this.category = category;
        this.isbn = isbn;
        this.available = available;
    }

    // getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthorName() { if(authorName.size()>1){ return authorName+",";} else{return String.valueOf(authorName);} }
    public String getCategory() { if(category.size()>1){ return " |"+category;} else{return String.valueOf(category);} }

    public void setAuthorName(ArrayList<Author> authorName) {
        for(Author a : authorName) {this.authorName.add(a.getFirst()+' '+a.getLast());}
        // meant to put every name into the string array
    }
    public void setCategoryName(ArrayList<Category> categoryName) {
        for(Category c : categoryName) {this.category.add(c.getCategory()+' ');}
        // meant to put every name into the string array
    }

    public String getIsbn() { return isbn; }
    public int areAvailable() { return available; }

    // if a method above this layer has the same method, does this instead
    public String toString() {
        String status = available>0 ? "Tillgänglig" : "Utlånad";
        return title + "-" + category + " – " + authorName + " (" + status + ")";
    }
}
