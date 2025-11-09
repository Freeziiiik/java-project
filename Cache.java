import java.util.LinkedList;

public class Cache<T> {
    private final int capacity;
    private final LinkedList<T> items;

    public Cache(int capacity) {
        this.capacity = capacity;
        this.items = new LinkedList<>();
    }

    public void add(T item) {
    if (items.size() >= capacity) {
        items.removeFirst();
    }
    items.addLast(item);
    }

    public boolean remove(T item) {
    return items.remove(item);
    }

    public boolean exists(T item) {
    return items.contains(item);
    }

    public T getFirst() {
    if (items.isEmpty()) return null;
    return items.getFirst();
    }

    public T getLast() {
    if (items.isEmpty()) return null;
    return items.getLast();
    }

    public T getItemByIndex(int index) {
    if (index < 0 || index >= items.size()) return null;
    return items.get(index);
    }
    
}