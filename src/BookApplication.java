import java.util.Scanner;
import java.util.List;
import java.util.Map;
import java.util.Comparator;

public class BookApplication
{
    // Encapsulation: Restricts direct access to the
    // application's Scanner.
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args)
    {
        int choice = -1;

        while (choice != 0)
        {
            displayMenu();
            choice = readInt();

            switch (choice)
            {
                case 1:
                    addBook();
                    break;

                case 2:
                    displayAllBooks();
                    break;

                case 3:
                    searchBooks();
                    break;

                case 4:
                    sortBooks();
                    break;

                case 5:
                    displayStatistics();
                    break;

                case 6:
                    displayRecentBooks();
                    break;

                case 7:
                    BookFileHandler.saveBooks();
                    break;

                case 8:
                    BookFileHandler.loadBooks();
                    break;

                case 0:
                    System.out.println("Exiting the app.");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number 0-8");
            }
        }
    }

    // Displays the main menu
    public static void displayMenu()
    {
        System.out.println("\n======= BOOK APPLICATION =======");
        System.out.println("1. Add a book");
        System.out.println("2. Display all books");
        System.out.println("3. Search books");
        System.out.println("4. Sort books");
        System.out.println("5. Display statistics");
        System.out.println("6. Display recently added books");
        System.out.println("7. Save books");
        System.out.println("8. Load books");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    // Choose to add a printed book or audiobook
    public static void addBook()
    {
        System.out.println("\n1. Printed Book");
        System.out.println("2. Audio Book");
        System.out.print("Select book type: ");

        int type = readInt();

        if (type != 1 && type != 2)
        {
            System.out.println("Invalid book type.");
            return;
        }

        System.out.print("Enter title: ");
        String title = readText();

        System.out.print("Enter author: ");
        String author = readText();

        System.out.print("Enter genre: ");
        String genre = readText();

        // Polymorphism: A Book reference can represent
        // either a PrintedBook or an AudioBook object.
        Book book;

        if (type == 1)
        {
            System.out.print("Enter number of pages: ");
            int pages = readInt();

            if (pages < 0)
            {
                System.out.println("Pages cannot be negative.");
                return;
            }

            book = new PrintedBook(title, author, genre, pages);
        }
        else
        {
            System.out.print("Enter duration in minutes: ");
            int minutes = readInt();

            if (minutes < 0)
            {
                System.out.println("Minutes cannot be negative.");
                return;
            }

            book = new AudioBook(title, author, genre, minutes);
        }

        Book.addBook(book);

        System.out.println("Book added successfully.");
    }

    // Display all stored books
    public static void displayAllBooks()
    {
        List<Book> books = Book.getAllBooks();

        if (books.isEmpty())
        {
            System.out.println("No books available.");
            return;
        }

        books.get(0).displayBooks();
    }

    // Search for books
    public static void searchBooks()
    {
        System.out.println("\n======= SEARCH BOOKS =======");
        System.out.println("1. Search by title");
        System.out.println("2. Search by author");
        System.out.println("3. Search by genre");
        System.out.println("4. Search by book type");
        System.out.print("Enter your choice: ");

        int choice = readInt();

        List<Book> results;

        switch (choice)
        {
            case 1:
                System.out.print("Enter title: ");
                results = Book.searchByTitle(sc.nextLine());
                break;

            case 2:
                System.out.print("Enter author: ");
                results = Book.searchByAuthor(sc.nextLine());
                break;

            case 3:
                System.out.print("Enter genre: ");
                results = Book.searchByGenre(sc.nextLine());
                break;

            case 4:
                System.out.print("Enter Printed or Audio: ");
                results = Book.searchByBookType(sc.nextLine());
                break;

            default:
                System.out.println("Invalid choice.");
                return;
        }

        displayResults(results);
    }

    // Display a list of books
    public static void displayResults(List<Book> results)
    {
        if (results.isEmpty())
        {
            System.out.println("No books found.");
            return;
        }

        for (Book book : results)
        {
            System.out.println(book);
            System.out.println();
        }
    }

    // Sort books by title, author, genre, etc.
    public static void sortBooks()
    {
        List<Book> books = Book.getAllBooks();

        if (books.isEmpty())
        {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n======= SORT BOOKS =======");
        System.out.println("1. Sort by title");
        System.out.println("2. Sort by author");
        System.out.println("3. Sort by genre");
        System.out.println("4. Sort by cost");
        System.out.println("5. Sort by book type");
        System.out.print("Enter your choice: ");

        int choice = readInt();

        switch (choice)
        {
            case 1:
                books.sort(Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER));
                break;

            case 2:
                books.sort(Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER));
                break;

            case 3:
                books.sort(Comparator.comparing(Book::getGenre, String.CASE_INSENSITIVE_ORDER));
                break;

            case 4:
                books.sort(Comparator.comparingDouble(Book::getCost));
                break;

            case 5:
                books.sort(Comparator.comparing(Book::getBookType));
                break;

            default:
                System.out.println("Invalid choice.");
                return;
        }

        displayResults(books);
    }

    // Display stats for all stored books
    // Abstraction: Uses existing methods to retrieve
    // statistics without implementing their calculations.
    public static void displayStatistics()
    {
        List<Book> books = Book.getAllBooks();

        if (books.isEmpty())
        {
            System.out.println("No books available.");
            return;
        }

        Book firstBook = books.get(0);

        int printedCount = 0;
        int audioCount = 0;

        double printedCost = 0;
        double audioCost = 0;

        double averagePages = 0;
        double averageDuration = 0;

        for (Book book : books)
        {
            if (book instanceof PrintedBook)
            {
                PrintedBook printed = (PrintedBook) book;

                printedCount++;
                printedCost += printed.getCost();
                averagePages = printed.getAveragePages();
            }
            else if (book instanceof AudioBook)
            {
                AudioBook audio = (AudioBook) book;

                audioCount++;
                audioCost += audio.getCost();
                averageDuration = audio.getAverageDuration();
            }
        }

        System.out.println("\n======= BOOK STATISTICS =======");

        System.out.println("Total books: " + books.size());
        System.out.println("Printed books: " + printedCount);
        System.out.println("Audio books: " + audioCount);

        System.out.printf("Total cost: $%.2f%n", firstBook.getTotalCost());

        System.out.printf("Total printed book cost: $%.2f%n", printedCost);

        System.out.printf("Total audio book cost: $%.2f%n", audioCost);

        System.out.printf("Average pages: %.2f%n", averagePages);

        System.out.printf("Average duration: %.2f minutes%n", averageDuration);

        System.out.println("\nBooks per genre:");

        Map<String, Integer> genreCounts = firstBook.numberBooksPerGenre();

        for (String genre : genreCounts.keySet())
        {
            System.out.println(genre + ": " + genreCounts.get(genre));
        }
    }

    // Display recently added books
    public static void displayRecentBooks()
    {
        List<Book> books = Book.getAllBooks();

        if (books.isEmpty())
        {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n======= RECENT BOOKS =======");
        System.out.println("1. Last six books");
        System.out.println("2. Last three printed books");
        System.out.println("3. Last three audio books");
        System.out.print("Enter your choice: ");

        int choice = readInt();

        switch (choice)
        {
            case 1:
                int count = 0;

                for (int i = books.size() - 1; i >= 0; i--)
                {
                    System.out.println(books.get(i));
                    System.out.println();

                    count++;

                    if (count == 6)
                    {
                        break;
                    }
                }
                break;

            case 2:
                for (Book book : books)
                {
                    if (book instanceof PrintedBook)
                    {
                        ((PrintedBook) book).displayLastThreePrintedBooks();
                        return;
                    }
                }

                System.out.println("No printed books available.");
                break;

            case 3:
                for (Book book : books)
                {
                    if (book instanceof AudioBook)
                    {
                        ((AudioBook) book).displayLastThreeAudioBooks();
                        return;
                    }
                }

                System.out.println("No audio books available.");
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }

    // Valid integer input
    public static int readInt()
    {
        while (true)
        {
            try
            {
                return Integer.parseInt(sc.nextLine().trim());
            }
            catch (NumberFormatException e)
            {
                System.out.print("Enter a valid integer: ");
            }
        }
    }

    // Valid text input
    public static String readText()
    {
        while (true)
        {
            String text = sc.nextLine().trim();

            if (!text.isEmpty() && !text.contains("|"))
            {
                return text;
            }

            System.out.print("Enter valid text without pipes: ");
        }
    }
}
