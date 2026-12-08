
package models;

/**
 * Represents a book in the library.
 * Inherits common properties from LibraryItem.
 */
public class Book extends LibraryItem {

    private String author;
    private String isbn;
    private BookStatus status;

    public Book(String id, String title,
                String author, String isbn) {

        super(id, title);

        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be empty");
        }

        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN cannot be empty");
        }

        this.author = author;
        this.isbn = isbn;
        this.status = BookStatus.AVAILABLE;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void setStatus(BookStatus status) {

        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }

        this.status = status;
    }
}
