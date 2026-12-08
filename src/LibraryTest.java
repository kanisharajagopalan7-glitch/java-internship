
import models.*;
import java.time.LocalDate;

public class LibraryTest {

    public static void main(String[] args) {

        models.Book book = new models.Book(
                "B101",
                "Java Programming",
                "James Gosling",
                "ISBN12345"
        );

        Member member = new Member(
                "M101",
                "Rahul",
                "rahul@gmail.com"
        );

        Loan loan = new Loan(
                "L101",
                book,
                member,
                LocalDate.now(),
                LocalDate.now().plusDays(14)
        );

        System.out.println("Book: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("Member: " + member.getName());
        System.out.println("Loan ID: " + loan.getLoanId());
        System.out.println("Status: " + book.getStatus());
        System.out.println("Due Date: " + loan.getDueDate());
    }
}
