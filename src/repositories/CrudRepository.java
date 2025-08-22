package repositories;

import java.util.List;
import java.util.Optional;


public interface CrudRepository<T, ID> {
    T save(T entity); // create or update (si tiene id, actualiza)
    Optional<T> findById(ID id);
    List<T> findAll();
    boolean deleteById(ID id);
}
