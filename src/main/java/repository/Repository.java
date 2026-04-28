package repository;

import java.util.List;

public interface Repository<T> {
    List<T> findAll();
    void save(T item);
    void delete(T item);
    void deleteById(int id);
    void getItemById(int id);
}
