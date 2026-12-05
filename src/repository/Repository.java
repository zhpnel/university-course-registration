package repository;

import model.Identifiable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Repository<T extends Identifiable> {
    protected final Map<String, T> items = new LinkedHashMap<>();

    public void save(T item) {
        items.put(item.getId(), item);
    }

    public Optional<T> findById(String id) {
        return Optional.ofNullable(items.get(id));
    }

    public List<T> findAll() {
        return new ArrayList<>(items.values());
    }

    public List<T> findAll(Comparator<T> order) {
        return items.values().stream()
                .sorted(order)
                .toList();
    }
}