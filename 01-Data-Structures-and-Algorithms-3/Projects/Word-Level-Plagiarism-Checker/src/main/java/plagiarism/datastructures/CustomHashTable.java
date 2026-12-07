package plagiarism.datastructures;

// A generic hash table built from scratch: our own hash function,
// our own buckets, and our own collision handling (chaining).
// This backs the word-frequency index and the CustomHashSet.
public class CustomHashTable<K, V> {

    private CustomLinkedList<Entry<K, V>>[] buckets;
    private int bucketCount;
    private int size;

    private static class Entry<K, V> {
        K key;
        V value;
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    @SuppressWarnings("unchecked")
    public CustomHashTable(int bucketCount) {
        this.bucketCount = bucketCount;
        this.buckets = new CustomLinkedList[bucketCount];
        for (int i = 0; i < bucketCount; i++) {
            buckets[i] = new CustomLinkedList<>();
        }
        this.size = 0;
    }

    public CustomHashTable() {
        this(101); // a prime bucket count spreads keys out more evenly
    }

    // Converts a key into a bucket index using Java's hashCode(),
    // then maps it into our bucket range with modulo.
    // Math.abs guards against negative hash codes.
    private int getBucketIndex(K key) {
        int hashCode = key.hashCode();
        return Math.abs(hashCode) % bucketCount;
    }

    // Inserts a key-value pair. If the key already exists, its value
    // is updated instead of creating a duplicate entry (this is the
    // "collision handling": multiple keys in the same bucket are simply
    // chained together in that bucket's linked list).
    public void put(K key, V value) {
        int index = getBucketIndex(key);
        CustomLinkedList<Entry<K, V>> bucket = buckets[index];

        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }
        bucket.add(new Entry<>(key, value));
        size++;
    }

    public V get(K key) {
        int index = getBucketIndex(key);
        CustomLinkedList<Entry<K, V>> bucket = buckets[index];
        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    public int size() {
        return size;
    }

    // Walks every bucket to collect all stored keys.
    // Used by CustomHashSet to list its elements.
    public CustomLinkedList<K> allKeys() {
        CustomLinkedList<K> keys = new CustomLinkedList<>();
        for (int i = 0; i < bucketCount; i++) {
            for (Entry<K, V> entry : buckets[i]) {
                keys.add(entry.key);
            }
        }
        return keys;
    }
}