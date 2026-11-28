import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

// Abstraction: Represents the common properties and
// behaviors shared by different types of books.
public abstract class Book implements BookInterface
{
    // Encapsulation: Private variables prevent direct
    // access to a book's internal data.
    private String title;
    private String author;
    private String genre;
    private double cost;
    private String bookType;

    private static final ArrayList<Book> books = new ArrayList<>();

    //Constructor
    public Book (String title, String author, String genre, double cost, String bookType)
    {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.cost = cost;
        this.bookType = bookType;
    }

    // Getter methods
    // Encapsulation: Public getters provide controlled
    // access to private instance variables.
    public String getTitle()
    {
        return title;
    }

    public String getAuthor()
    {
        return author;
    }

    public String getGenre()
    {
        return genre;
    }

    public String getBookType()
    {
        return bookType;
    }

    // Implemented interface methods
    // Polymorphism: Calls the appropriate getCost()
    // implementation based on the object's actual type.
    @Override
    public double getTotalCost()
    {
        double total = 0;

        for (int i = 0; i < books.size(); i++)
        {
            total += books.get(i).getCost();
        }

        return total;
    }

    @Override
    public Map<String, Integer> numberBooksPerGenre()
    {
        Map<String, Integer> genreCounts = new HashMap<>();

        for (int i = 0; i < books.size(); i++)
        {
            String genre = books.get(i).getGenre();

            if (genreCounts.containsKey(genre))
            {
                genreCounts.put(genre, genreCounts.get(genre) + 1);
            }
            else
            {
                genreCounts.put(genre, 1);
            }
        }

        return genreCounts;
    }

    // Searching Functionality Methods
    public static List<Book> searchByTitle(String title)
    {
        List<Book> results = new ArrayList<>();

        for (int i = 0; i < books.size(); i++)
        {
            if (books.get(i).getTitle().toLowerCase().contains(title.toLowerCase()))
            {
                results.add(books.get(i));
            }
        }

        return results;
    }

    public static List<Book> searchByAuthor(String author)
    {
        List<Book> results = new ArrayList<>();

        for (int i = 0; i < books.size(); i++)
        {
            if (books.get(i).getAuthor().equalsIgnoreCase(author))
            {
                results.add(books.get(i));
            }
        }

        return results;
    }

    public static List<Book> searchByGenre(String genre)
    {
        List<Book> results = new ArrayList<>();

        for (int i = 0; i < books.size(); i++)
        {
            if (books.get(i).getGenre().equalsIgnoreCase(genre))
            {
                results.add(books.get(i));
            }
        }

        return results;
    }

    public static List<Book> searchByBookType(String bookType)
    {
        List<Book> results = new ArrayList<>();

        for (int i = 0; i < books.size(); i++)
        {
            if (books.get(i).getBookType().equalsIgnoreCase(bookType))
            {
                results.add(books.get(i));
            }
        }

        return results;
    }

    @Override
    public List<Book> getBooks()
    {
        return books;
    }

    public static void addBook(Book book)
    {
        books.add(book);
    }

    public static void clearBooks()
    {
        books.clear();
    }

    //FileHandler Helpers
    public static List<Book> getAllBooks()
    {
        return new ArrayList<>(books);
    }


    // Abstract method
    // Abstraction: Each subclass must provide its own
    // implementation for calculating cost.
    public abstract double getCost();

    @Override
    public String toString()
    {
        return "Title: " + title +
                "\nAuthor: " + author +
                "\nGenre: " + genre +
                "\nBook Type: " + bookType +
                "\nCost: $" + String.format("%.2f", getCost());
    }
}