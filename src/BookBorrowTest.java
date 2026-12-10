
import exceptions.BookAlreadyBorrowedException;

public class BookBorrowTest {

    public static void borrowBook(boolean isBorrowed)
            throws BookAlreadyBorrowedException {

        if (isBorrowed) {
            throw new BookAlreadyBorrowedException(
                    "This book is already borrowed!"
            );
        }

        System.out.println("Book borrowed successfully!");
    }

    public static void main(String[] args) {

        try {
            borrowBook(true);

        } catch (BookAlreadyBorrowedException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
