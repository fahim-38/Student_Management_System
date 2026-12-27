package service;
import model.Entity;
import serialization.SerializationManager;
import util.ValidationUtil;
import java.util.*;

public abstract class Service<T extends Entity> {
    private final SerializationManager<T> store;
    private List<T> items;

    protected Service(String file) {
        store = new SerializationManager<>(file);
        items = store.load();
    }
    public List<T> getAll() { return Collections.unmodifiableList(items); }
    public boolean exists(String id) { return items.stream().anyMatch(x -> x.getId().equalsIgnoreCase(id)); }

    public void add(T item) {
        ValidationUtil.check(!exists(item.getId()), "ID already exists.");
        validate(item);
        List<T> copy = new ArrayList<>(items);
        copy.add(item);
        commit(copy);
    }
    public void update(T item) {
        ValidationUtil.check(exists(item.getId()), "Select a saved record first.");
        validate(item);
        List<T> copy = new ArrayList<>(items);
        copy.replaceAll(x -> x.getId().equalsIgnoreCase(item.getId()) ? item : x);
        commit(copy);
    }
    public void delete(String id) {
        checkDelete(id);
        List<T> copy = new ArrayList<>(items);
        copy.removeIf(x -> x.getId().equalsIgnoreCase(id));
        commit(copy);
    }
    private void commit(List<T> copy) { store.save(copy); items = copy; }
    protected abstract void validate(T item);
    protected void checkDelete(String id) { }
}
