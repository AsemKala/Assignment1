import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Library {

    private List<Book> books = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt();

            switch (choice) {
                case 1 -> printAllBooks();
                case 2 -> addNewBook();
                case 3 -> searchByTitle();
                case 4 -> borrowBook();
                case 5 -> returnBook();
                case 6 -> deleteBookById();
                case 7 -> {
                    System.out.println("Goodbye");
                    running = false;
                }
                default -> System.out.println("Incorrect command");
            }
        }
    }

    private void printMenu() {
        System.out.println("""
                Welcome to Library App!
                1. Print all books
                2. Add new book
                3. Search books by title
                4. Borrow a book
                5. Return a book
                6. Delete a book by id
                7. Quit
                """);
    }

    private void printAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
            System.out.println("----------");
        }
    }

    private void addNewBook() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        System.out.print("Enter year: ");
        int year = readInt();

        Book book = new Book(title, author, year);
        books.add(book);

        System.out.println("Book added successfully");
    }

    private void searchByTitle() {
        System.out.print("Enter part of the title: ");
        String search = scanner.nextLine().toLowerCase();

        boolean found = false;

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(search)) {
                System.out.println(book);
                System.out.println("----------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found");
        }
    }

    private void borrowBook() {
        System.out.print("Enter book id: ");
        int id = readInt();

        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        if (book.isAvailable()) {
            book.markAsBorrowed();
            System.out.println("Book borrowed");
        } else {
            System.out.println("Book is already borrowed");
        }
    }

    private void returnBook() {
        System.out.print("Enter book id: ");
        int id = readInt();

        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        if (!book.isAvailable()) {
            book.markAsReturned();
            System.out.println("Book returned");
        } else {
            System.out.println("Book was not borrowed");
        }
    }

    private void deleteBookById() {
        System.out.print("Enter book id: ");
        int id = readInt();

        Book book = findBookById(id);

        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        books.remove(book);
        System.out.println("Book deleted");
    }

    private Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Enter a number: ");
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}
