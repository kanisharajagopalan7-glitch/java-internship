
import exceptions.BookNotFoundException;

public class MemberService {

    private static final int MAX_BOOKS = 3;

    public void borrowBook(int borrowedBooks)
            throws BookNotFoundException.MemberLimitException {

        if (borrowedBooks >= MAX_BOOKS) {
            throw new BookNotFoundException.MemberLimitException(
                    "Member cannot borrow more than 3 books!"
            );
        }

        System.out.println("Book borrowed successfully!");
    }
}
