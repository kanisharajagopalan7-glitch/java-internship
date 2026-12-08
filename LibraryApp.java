public class LibraryApp {

    public static void main(String[] args) {

        Book book1 = new Book(101, "Java Programming",
                "James Gosling", 450.50);

        Book book2 = new Book(102, "Spring Boot",
                "Craig Walls", 599.00);

        Book book3 = new Book(103, "Clean Code",
                "Robert Martin", 650.00);

        System.out.println("---------------------------------------------------------------");

        System.out.printf("%-10s %-22s %-20s %-10s%n",
                "Book ID", "Book Name", "Author", "Price");

        System.out.println("---------------------------------------------------------------");

        System.out.printf("%-10d %-22s %-20s %-10.2f%n",
                book1.bookId(), book1.bookName(),
                book1.author(), book1.price());

        System.out.printf("%-10d %-22s %-20s %-10.2f%n",
                book2.bookId(), book2.bookName(),
                book2.author(), book2.price());

        System.out.printf("%-10d %-22s %-20s %-10.2f%n",
                book3.bookId(), book3.bookName(),
                book3.author(), book3.price());

        System.out.println("---------------------------------------------------------------");
    }
}