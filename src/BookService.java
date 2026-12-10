
import models.Book;
import exceptions.BookNotFoundException;
import java.util.List;

public class BookService {

    private List<Book> books;

    public BookService(List<Book> books) {
        this.books = books;
    }

    public Book findBookById(String bookId)
            throws BookNotFoundException {

        for (Book book : books) {

            if (book.getId().equals(bookId)) {
                return book;
            }
        }

        throw new BookNotFoundException(
                "Book not found with ID: " + bookId
        );
    }
}
