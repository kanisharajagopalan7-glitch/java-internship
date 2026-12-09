import models.Book;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
public class BookSorter {

    public static void main(String[] args) {

        List<Book> books = new ArrayList<>();

        books.add(new Book("B101", "Python Basics",
                "Mark", "ISBN101", 2018));

        books.add(new Book("B102", "Java Programming",
                "James", "ISBN102", 2020));

        books.add(new Book("B103", "Database Systems",
                "David", "ISBN103", 2022));

        // 1. Sort by Title
        List<Book> byTitle = books.stream()
                .sorted(Comparator.comparing(Book::getTitle))
                .collect(Collectors.toList());

        System.out.println("Books sorted by Title:");
        byTitle.forEach(book ->
                System.out.println(book.getTitle()));

        // 2. Sort by Author
        List<Book> byAuthor = books.stream()
                .sorted(Comparator.comparing(Book::getAuthor))
                .collect(Collectors.toList());

        System.out.println("\nBooks sorted by Author:");
        byAuthor.forEach(book ->
                System.out.println(book.getAuthor()));

        // 3. Sort by Year
        List<Book> byYear = books.stream()
                .sorted(Comparator.comparingInt(Book::getYear))
                .collect(Collectors.toList());

        System.out.println("\nBooks sorted by Year:");
        byYear.forEach(book ->
                System.out.println(book.getTitle()
                        + " - " + book.getYear()));
        // 4. Comparator Chaining
        List<Book> chainedSort = books.stream()
                .sorted(
                        Comparator.comparingInt(Book::getYear)
                                .thenComparing(Book::getTitle)
                                .thenComparing(Book::getAuthor)
                )
                .collect(Collectors.toList());

        System.out.println("\nBooks sorted by Year, Title and Author:");

        chainedSort.forEach(book ->
                System.out.println(book.getYear() + " - "
                        + book.getTitle() + " - "
                        + book.getAuthor()));
        // 5. Stream filter()
        List<Book> recentBooks = books.stream()
                .filter(book -> book.getYear() > 2019)
                .collect(Collectors.toList());

        System.out.println("\nBooks published after 2019:");

        recentBooks.forEach(book ->
                System.out.println(book.getTitle()));
        // 6. Stream map()
        List<String> bookTitles = books.stream()
                .map(Book::getTitle)
                .collect(Collectors.toList());

        System.out.println("\nBook Titles:");

        bookTitles.forEach(System.out::println);
        // 7. Stream reduce()
        int totalYears = books.stream()
                .map(Book::getYear)
                .reduce(0, Integer::sum);

        System.out.println("\nSum of Publication Years: " + totalYears);
        // 8. Optional
        Optional<String> optionalBook = Optional.ofNullable(null);

        System.out.println("\nOptional Example:");
        System.out.println(optionalBook.orElse("Book not found"));
    }


    }


