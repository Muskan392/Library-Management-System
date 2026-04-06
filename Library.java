import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Library {
    // Using Collections (ArrayList) to manage data without a database
    private List<Book> books;
    private List<User> users;
    private List<Transaction> activeTransactions;

    // Library constructor initializes the empty lists
    public Library() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
        this.activeTransactions = new ArrayList<>();
    }

    // --- Core Methods ---
    
    // Add Book Method
    public void addBook(int id, String title, String author) {
        if (findBookById(id).isPresent()) { // Edge Case: Prevent duplicate IDs
            System.out.println("Error: A book with ID " + id + " already exists.");
            return;
        }
        books.add(new Book(id, title, author));
        System.out.println("Success: Book added to library!");
    }

    // View All Books Method
    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("Library is currently empty.");
            return;
        }
        System.out.println("\n--- All Books ---");
        for (Book book : books) { // For-each loop makes it readable
            System.out.println(book);
        }
    }

    // Search Books Method (by title or author)
    public void searchBooks(String keyword) {
        boolean found = false;
        String lowerKeyword = keyword.toLowerCase();
        for (Book book : books) {
            // Check if title or author contains the search keyword
            if (book.getTitle().toLowerCase().contains(lowerKeyword) || 
                book.getAuthor().toLowerCase().contains(lowerKeyword)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) { // Edge Case: Nothing matched
            System.out.println("No matching books found for: " + keyword);
        }
    }

    // Register User Method
    public void registerUser(int id, String name) {
        if (findUserById(id).isPresent()) { // Edge Case: Prevent duplicate IDs
            System.out.println("Error: A user with ID " + id + " already exists.");
            return;
        }
        users.add(new User(id, name));
        System.out.println("Success: User registered!");
    }

    // Issue Book Method
    public void issueBook(int bookId, int userId) {
        Optional<Book> bookOpt = findBookById(bookId);
        Optional<User> userOpt = findUserById(userId);

        // Validation Checks
        if (bookOpt.isEmpty()) {
            System.out.println("Error: Book not found.");
            return;
        }
        if (userOpt.isEmpty()) {
            System.out.println("Error: User not found.");
            return;
        }

        Book book = bookOpt.get();
        User user = userOpt.get();

        if (!book.isAvailable()) { // Edge case: Book already taken
            System.out.println("Error: Book is currently checked out by someone else.");
            return;
        }

        // Logic: Mark unavailable, store the transaction
        book.setAvailable(false);
        Transaction transaction = new Transaction(book, user);
        activeTransactions.add(transaction);
        System.out.println("Success: Book issued! Please return by: " + transaction.getDueDate());
    }

    // Return Book Method
    public void returnBook(int bookId) {
        Optional<Transaction> transactionOpt = findTransactionByBookId(bookId);

        if (transactionOpt.isEmpty()) { // Edge case: No current transaction for this book
            System.out.println("Error: This book isn't currently issued.");
            return;
        }

        Transaction transaction = transactionOpt.get();
        Book book = transaction.getBook();
        
        // Logic: Undo transaction, make available
        book.setAvailable(true);
        activeTransactions.remove(transaction);

        // Calculate and check fine if any
        LocalDate returnDate = LocalDate.now();
        long fine = transaction.calculateFine(returnDate);

        System.out.println("Success: Book returned.");
        if (fine > 0) {
            System.out.println("Penalty: Book was returned late. Outstanding fine: " + fine + " Rs/Units.");
        }
    }

    // Show Issued Books Method
    public void showIssuedBooks() {
        if (activeTransactions.isEmpty()) {
            System.out.println("No books are currently issued.");
            return;
        }
        System.out.println("\n--- Currently Issued Books ---");
        for (Transaction t : activeTransactions) {
            System.out.println(t);
        }
    }

    // --- Helper Methods ---
    // Using Streams for cleaner functional lookups
    
    private Optional<Book> findBookById(int id) {
        return books.stream().filter(b -> b.getId() == id).findFirst();
    }

    private Optional<User> findUserById(int id) {
        return users.stream().filter(u -> u.getId() == id).findFirst();
    }

    private Optional<Transaction> findTransactionByBookId(int bookId) {
        return activeTransactions.stream().filter(t -> t.getBook().getId() == bookId).findFirst();
    }
}
