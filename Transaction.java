import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Transaction {
    // References to the involved objects (Association)
    private Book book;
    private User user;
    private LocalDate issueDate;
    private LocalDate dueDate;

    // Constructor sets dates automatically when a transaction is created
    public Transaction(Book book, User user) {
        this.book = book;
        this.user = user;
        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(14); // Standard borrowing period is 14 days
    }

    // Getters
    public Book getBook() { return book; }
    public User getUser() { return user; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }

    // Calculate fine: Penalty logic for returning books late
    public long calculateFine(LocalDate returnDate) {
        if (returnDate.isAfter(dueDate)) { // If book is returned late
            long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
            return daysLate * 10; // Fine is 10 currency units per day
        }
        return 0; // No fine if returned on or before due date
    }

    @Override
    public String toString() {
        return "Transaction -> " + user.getName() + " borrowed '" + book.getTitle() + "' on " + issueDate + " (Due: " + dueDate + ")";
    }
}
