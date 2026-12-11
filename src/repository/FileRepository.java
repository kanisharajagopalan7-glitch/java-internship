
package repository;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.fasterxml.jackson.databind.ObjectMapper;

import models.Book;
import models.BookStatus;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileRepository {

    private static final Path CSV_PATH = Path.of("books.csv");
    private static final Path JSON_PATH = Path.of("books.json");

    private final ObjectMapper objectMapper = new ObjectMapper();

    // Load books from CSV
    public List<Book> load() throws Exception {

        List<Book> books = new ArrayList<>();

        if (!Files.exists(CSV_PATH)) {
            return books;
        }

        try (CSVReader reader =
                     new CSVReader(new FileReader(CSV_PATH.toFile()))) {

            String[] row;

            while ((row = reader.readNext()) != null) {

                // Skip header row
                if (row[0].equalsIgnoreCase("id")) {
                    continue;
                }

                // Skip incomplete rows
                if (row.length < 6) {
                    continue;
                }

                // Skip rows where year is not a number
                int year;

                try {
                    year = Integer.parseInt(row[4].trim());
                } catch (NumberFormatException e) {
                    continue;
                }

                Book book = new Book(
                        row[0].trim(),
                        row[1].trim(),
                        row[2].trim(),
                        row[3].trim(),
                        year
                );

                book.setStatus(
                        BookStatus.valueOf(row[5].trim().toUpperCase())
                );

                books.add(book);
            }
        }

        return books;
    }

    // Save books to CSV and JSON
    public void save(List<Book> books) throws IOException {

        try (CSVWriter writer =
                     new CSVWriter(new FileWriter(CSV_PATH.toFile()))) {

            writer.writeNext(new String[]{
                    "id", "title", "author", "isbn", "year", "status"
            });

            for (Book book : books) {

                writer.writeNext(new String[]{
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getIsbn(),
                        String.valueOf(book.getYear()),
                        book.getStatus().name()
                });
            }
        }

        objectMapper.writerWithDefaultPrettyPrinter()
                .writeValue(JSON_PATH.toFile(), books);
    }
}
