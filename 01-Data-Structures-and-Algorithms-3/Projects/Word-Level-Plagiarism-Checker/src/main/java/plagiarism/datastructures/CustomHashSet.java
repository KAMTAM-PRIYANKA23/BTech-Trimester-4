package plagiarism.datastructures;

// A Set is really just a Map where only the keys matter.
// Rather than writing hashing logic a second time, we reuse
// CustomHashTable internally and ignore its values.
public class CustomHashSet<T> {

    private CustomHashTable<T, Boolean> table;

    public CustomHashSet() {
        table = new CustomHashTable<>();
    }

    public void add(T item) {
        table.put(item, Boolean.TRUE);
    }

    public boolean contains(T item) {
        return table.containsKey(item);
    }

    public int size() {
        return table.size();
    }

    public CustomLinkedList<T> elements() {
        return table.allKeys();
    }
}