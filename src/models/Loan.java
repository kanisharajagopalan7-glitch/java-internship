
package models;

import java.time.LocalDate;

/**
 * Represents a book borrowing transaction.
 */
public class Loan {

    private String loanId;
    private Book book;
    private Member member;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    public Loan(String loanId, Book book, Member member,
                LocalDate borrowDate, LocalDate dueDate) {

        if (loanId == null || loanId.isBlank()) {
            throw new IllegalArgumentException("Loan ID cannot be empty");
        }

        if (book == null || member == null) {
            throw new IllegalArgumentException("Book and Member are required");
        }

        if (borrowDate == null || dueDate == null) {
            throw new IllegalArgumentException("Dates cannot be null");
        }

        if (dueDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException("Due date cannot be before borrow date");
        }

        this.loanId = loanId;
        this.book = book;
        this.member = member;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public String getLoanId() {
        return loanId;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}
