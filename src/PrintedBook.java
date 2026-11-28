import java.util.ArrayList;
import java.util.List;

// Inheritance: PrintedBook inherits common properties
// and methods from the Book class.
public class PrintedBook extends Book
{
    // Encapsulation: Protects the number of pages.
    private int pages;

    // Constructor
    public PrintedBook(String title, String author, String genre, int pages)
    {
        super(title, author, genre, pages * 0.50, "Printed");
        this.pages = pages;
    }

    // Getter method
    // Encapsulation: Public getters provide controlled
    // access to private instance variables.
    public int getPages()
    {
        return pages;
    }

    // Calculate the cost of an individual printed book
    // Polymorphism: Overrides the abstract getCost()
    // method to calculate the cost of a printed book.
    @Override
    public double getCost()
    {
        return pages * 0.50;
    }

    // Calculate the average pages of all printed books
    public double getAveragePages()
    {
        int totalPages = 0;
        int count = 0;

        List<Book> books = getBooks();

        for (int i = 0; i < books.size(); i++)
        {
            if (books.get(i) instanceof PrintedBook)
            {
                PrintedBook book = (PrintedBook) books.get(i);

                totalPages += book.getPages();
                count++;
            }
        }

        if (count == 0)
        {
            return 0;
        }

        return (double) totalPages / count;
    }

    // Get the last three printed books
    public List<PrintedBook> getLastThreePrintedBooks()
    {
        List<PrintedBook> lastThree = new ArrayList<>();
        List<Book> books = getBooks();

        for (int i = books.size() - 1; i >= 0; i--)
        {
            if (books.get(i) instanceof PrintedBook)
            {
                lastThree.add((PrintedBook) books.get(i));
            }

            if (lastThree.size() == 3)
            {
                break;
            }
        }

        return lastThree;
    }

    // Display the last three printed books
    public void displayLastThreePrintedBooks()
    {
        List<PrintedBook> lastThree = getLastThreePrintedBooks();

        for (PrintedBook printedBook : lastThree) {
            System.out.println(printedBook);
            System.out.println();
        }
    }

    // Display full printed book details
    @Override
    public String toString()
    {
        return super.toString() + "\nPages: " + pages;
    }
}