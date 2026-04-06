import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Instantiate the main Library controller class
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        // Populate system with some initial data for demonstration purposes
        library.addBook(101, "Effective Java", "Joshua Bloch");
        library.addBook(102, "Clean Code", "Robert C. Martin");
        library.registerUser(1, "Alice Smith");

        System.out.println("\n======================================");
        System.out.println("  Welcome to Library Management System  ");
        System.out.println("======================================");

        // Infinite loop to keep the console UI running until 'Exit' is pressed
        while (!exit) {
            System.out.println("\nMenu Options:");
            System.out.println("1. Add a New Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Books (Title/Author)");
            System.out.println("4. Register a New User");
            System.out.println("5. Issue a Book");
            System.out.println("6. Return a Book");
            System.out.println("7. Show All Issued Books");
            System.out.println("8. Exit");
            System.out.print("Enter your choice (1-8): ");

            // Input Validation loop
            String input = scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue; // Skips rest of iterations and prompts menu again
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = readInt(scanner);
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    if(bookId != -1 && !title.isBlank() && !author.isBlank()) {
                        library.addBook(bookId, title, author);
                    } else {
                        System.out.println("Invalid input data!");
                    }
                    break;
                case 2:
                    library.viewAllBooks();
                    break;
                case 3:
                    System.out.print("Enter keyword: ");
                    String keyword = scanner.nextLine();
                    library.searchBooks(keyword);
                    break;
                case 4:
                    System.out.print("Enter User ID: ");
                    int userId = readInt(scanner);
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    if(userId != -1 && !name.isBlank()) {
                        library.registerUser(userId, name);
                    } else {
                        System.out.println("Invalid input data!");
                    }
                    break;
                case 5:
                    System.out.print("Enter Book ID to Issue: ");
                    int issueBookId = readInt(scanner);
                    System.out.print("Enter User ID: ");
                    int issueUserId = readInt(scanner);
                    if (issueBookId != -1 && issueUserId != -1) {
                        library.issueBook(issueBookId, issueUserId);
                    }
                    break;
                case 6:
                    System.out.print("Enter Book ID to Return: ");
                    int returnBookId = readInt(scanner);
                    if (returnBookId != -1) {
                        library.returnBook(returnBookId);
                    }
                    break;
                case 7:
                    library.showIssuedBooks();
                    break;
                case 8:
                    exit = true;
                    System.out.println("System shutting down. Goodbye!");
                    break;
                default:
                    System.out.println("Please enter a valid option (1-8).");
            }
        }
        scanner.close(); // Prevent resource leaks
    }

    // Cleanly handles parseInt NumberFormatException to avoid crashes
    private static int readInt(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Error: numeric value expected.");
            return -1;
        }
    }
}
