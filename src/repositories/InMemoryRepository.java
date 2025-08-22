package repositories;

import models.BaseEntity;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;


// Herencia + Polimorfismo: repositorio genérico reutilizable para todas las entidades
public abstract class InMemoryRepository<T extends BaseEntity> implements CrudRepository<T, Integer> {
    protected final Map<Integer, T> data = new LinkedHashMap<>();
    private final AtomicInteger sec = new AtomicInteger(0);


    @Override
    public T save(T entity) {
        if (entity.getId() == null) {
            entity.setId(sec.incrementAndGet());
        }
        data.put(entity.getId(), entity);
        return entity;
    }


    @Override
    public Optional<T> findById(Integer id) { return Optional.ofNullable(data.get(id)); }


    @Override
    public List<T> findAll() { return new ArrayList<>(data.values()); }


    @Override
    public boolean deleteById(Integer id) { return data.remove(id) != null; }
}
