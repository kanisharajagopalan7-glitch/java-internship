
package repository;

/**
 * Generic repository interface for managing objects.
 *
 * @param <T> the type of object stored
 */
public interface Repository<T> {

    void save(T item);

    T findById(String id);

    void delete(String id);
}
