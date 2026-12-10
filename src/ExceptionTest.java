
import models.Book;
import java.util.ArrayList;
import java.util.List;

public class ExceptionTest {

    public static void main(String[] args) {

        List<Book> books = new ArrayList<>();

        BookService service = new BookService(books);

        try {
            service.findBookById("B101");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
