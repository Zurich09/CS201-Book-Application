import java.util.ArrayList;
import java.util.List;

// Inheritance: AudioBook inherits common properties
// and methods from the Book class.
public class AudioBook extends Book
{
    // Encapsulation: Protects the audiobook's duration.
    private int minutes;

    // Constructor
    public AudioBook(String title, String author, String genre, int minutes)
    {
        super(title, author, genre, minutes * 0.25, "Audio");
        this.minutes = minutes;
    }


    // Getter method
    // Encapsulation: Public getters provide controlled
    // access to private instance variables.
    public int getMinutes()
    {
        return minutes;
    }

    // Calculate the cost of an individual audiobook
    // Polymorphism: Overrides the abstract getCost()
    // method to calculate the cost of an audiobook.
    @Override
    public double getCost()
    {
        return minutes * 0.25;
    }

    // Calculate the average duration of all audiobooks
    public double getAverageDuration()
    {
        int totalMinutes = 0;
        int count = 0;

        List<Book> books = getBooks();

        for (int i = 0; i < books.size(); i++)
        {
            if (books.get(i) instanceof AudioBook)
            {
                AudioBook book = (AudioBook) books.get(i);

                totalMinutes += book.getMinutes();
                count++;
            }
        }

        if (count == 0)
        {
            return 0;
        }

        return (double) totalMinutes / count;
    }

    // Get the last three audiobooks
    public List<AudioBook> getLastThreeAudioBooks()
    {
        List<AudioBook> lastThree = new ArrayList<>();
        List<Book> books = getBooks();

        for (int i = books.size() - 1; i >= 0; i--)
        {
            if (books.get(i) instanceof AudioBook)
            {
                lastThree.add((AudioBook) books.get(i));
            }

            if (lastThree.size() == 3)
            {
                break;
            }
        }

        return lastThree;
    }

    // Display the last three audiobooks
    public void displayLastThreeAudioBooks()
    {
        List<AudioBook> lastThree = getLastThreeAudioBooks();

        for (AudioBook audioBook : lastThree) {
            System.out.println(audioBook);
            System.out.println();
        }
    }

    // Display full audiobook details
    @Override
    public String toString()
    {
        return super.toString() + "\nMinutes: " + minutes;
    }
}