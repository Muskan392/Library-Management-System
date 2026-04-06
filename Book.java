public class Book {
    // Attributes encapsulating the data
    private int id;
    private String title;
    private String author;
    private boolean isAvailable;

    // Constructor to initialize a newly added book
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true; // By default, a new book is always available
    }

    // Getters and Setters to access and modify data safely
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return isAvailable; }

    public void setAvailable(boolean available) { isAvailable = available; }

    // toString method to display book details cleanly
    @Override
    public String toString() {
        return "Book ID: " + id + " | Title: " + title + " | Author: " + author + " | Available: " + (isAvailable ? "Yes" : "No");
    }
}
