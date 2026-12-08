
package models;

/**
 * Represents a common library item.
 * This is the parent class for library items.
 */
public abstract class LibraryItem {

    private String id;
    private String title;

    public LibraryItem(String id, String title) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be empty");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }

        this.id = id;
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
