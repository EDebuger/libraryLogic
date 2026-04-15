package dto;

public class BookDTO {

    private int id;
    private String title;
    private String authorName;
    private String isbn;
    private int available;

    public BookDTO(int id, String title, String authorName, String isbn, int available) {
        this.id = id;
        this.title = title;
        this.authorName = authorName;
        this.isbn = isbn;
        this.available = available;
    }

    // getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthorName() { return authorName; }
    public String getIsbn() { return isbn; }
    public int areAvailable() { return available; }

    @Override // if a method above this layer has the same method, does this instead
    public String toString() {
        String status = available>0 ? "Tillgänglig" : "Utlånad";
        return title + " – " + authorName + " (" + status + ")";
    }
}
