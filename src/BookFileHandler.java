import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BookFileHandler
{
    // Encapsulation: Keeps the storage file name private
    // to the file handling class.
    private static final String FILE_NAME = "book.txt";

    // Abstraction: Allows the application to save books
    // without knowing the details of file writing.
    public static void saveBooks()
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME)))
        {
            List<Book> books = Book.getAllBooks();

            for (Book book : books)
            {
                int amount;

                if (book instanceof PrintedBook)
                {
                    amount = ((PrintedBook) book).getPages();
                }
                else
                {
                    amount = ((AudioBook) book).getMinutes();
                }

                writer.write(book.getBookType() + "|" +
                        book.getTitle() + "|" +
                        book.getAuthor() + "|" +
                        book.getGenre() + "|" +
                        amount);

                writer.newLine();
            }

            System.out.println("Book saved successfully");
        }
        catch (IOException e )
        {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    // Abstraction: Hides the process of reading files
    // and reconstructing book objects.
    public static void loadBooks()
    {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME)))
        {
            List<Book> loadedBooks = new ArrayList<>();
            String line;

            while ((line = reader.readLine()) != null)
            {
                String[] data = line.split("\\|", -1);

                if (data.length != 5)
                {
                    throw new IOException("Invalid book data.");
                }

                String type = data[0];
                String title = data[1];
                String author = data[2];
                String genre = data[3];
                int amount = Integer.parseInt(data[4]);

                if (type.equalsIgnoreCase("Printed"))
                {
                    loadedBooks.add(new PrintedBook(title, author, genre, amount));
                }
                else if (type.equalsIgnoreCase("Audio"))
                {
                    loadedBooks.add(new AudioBook(title, author, genre, amount));
                }
                else
                {
                    throw new IOException("Invalid book type.");
                }
            }

            Book.clearBooks();

            for (Book book : loadedBooks)
            {
                Book.addBook(book);
            }

            System.out.println("Books loaded successfully.");
        }
        catch (FileNotFoundException e)
        {
            System.out.println("No saved book file found.");
        }
        catch (IOException | NumberFormatException e)
        {
            System.out.println("Error loading books: " + e.getMessage());
        }
    }
}
