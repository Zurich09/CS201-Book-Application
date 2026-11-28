import java.util.List;
import java.util.Map;

// Abstraction: Defines the required behavior for books
// without specifying all implementation details.
public interface BookInterface
{

    List<Book> getBooks();

    default void displayBooks()
    {
        for (Book book : getBooks())
        {
            System.out.println(book);
        }
    }

    Map<String, Integer> numberBooksPerGenre();

    double getTotalCost();
}