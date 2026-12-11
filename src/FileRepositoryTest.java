
import repository.FileRepository;
import models.Book;

import java.util.List;

public class FileRepositoryTest {

    public static void main(String[] args) {

        FileRepository repository = new FileRepository();

        try {

            // Load books from CSV
            List<Book> books = repository.load();

            System.out.println("Books loaded: " + books.size());

            for (Book book : books) {
                System.out.println(
                        book.getId() + " - " +
                                book.getTitle() + " - " +
                                book.getAuthor()
                );
            }

            // Save books to CSV and JSON
            repository.save(books);

            System.out.println("\nBooks saved successfully!");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
