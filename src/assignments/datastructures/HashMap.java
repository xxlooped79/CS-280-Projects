
package assignments.datastructures;

import adt.Map;
import adt.OrderedPair;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A hash map that stores keys and values in a hash table.
 *
 * Each bucket uses a Vector to store key-value pairs.
 * If a bucket would have more than five items,
 * the table is resized and all items are added again.
 *
 * @param <K> the type of keys
 * @param <V> the type of values
 */
public class HashMap<K, V> implements Map<K, V> {

    /** The starting size of the hash table. */
    public static final int INITIAL_CAPACITY = 10;

    /** The maximum number of items in one bucket. */
    public static final int MAX_BUCKET_SIZE = 5;

    private Vector<KeyValuePair<K, V>>[] table;
    private int size;

    /**
     * Initialize an empty hash map.
     */
    @SuppressWarnings("unchecked")
    public HashMap() {
        this.table = (Vector<KeyValuePair<K, V>>[])
                new Vector[INITIAL_CAPACITY];

        this.size = 0;

        for (int i = 0; i < this.table.length; i++) {
            this.table[i] = new Vector<>();
        }
    }

    /**
     * Compute the number of items in the map.
     *
     * @return the number of items
     */
    @Override
    public int length() {
        return this.size;
    }

    /**
     * Find the bucket index for a key.
     *
     * @param key the key
     * @return the bucket index
     */
    private int hash(K key) {
        return Math.floorMod(key.hashCode(), this.table.length);
    }

    /**
     * Check if the map contains a key.
     *
     * @param key the key to find
     * @return true if the key exists
     */
    @Override
    public boolean contains(K key) {
        int index = this.hash(key);

        for (int i = 0; i < this.table[index].length(); i++) {
            KeyValuePair<K, V> pair = this.table[index].at(i);

            if (pair.first().equals(key)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Get the value stored with a key.
     *
     * @param key the key to find
     * @return the value or null if not found
     */
    @Override
    public V get(K key) {
        int index = this.hash(key);

        for (int i = 0; i < this.table[index].length(); i++) {
            KeyValuePair<K, V> pair = this.table[index].at(i);

            if (pair.first().equals(key)) {
                return pair.second();
            }
        }

        return null;
    }

    /**
     * Add a key and value to the map.
     * If the key already exists, update its value.
     *
     * @param key the key
     * @param value the value
     * @return the old value or null if new
     */
    @Override
    public V put(K key, V value) {
        int index = this.hash(key);

        for (int i = 0; i < this.table[index].length(); i++) {
            KeyValuePair<K, V> pair = this.table[index].at(i);

            if (pair.first().equals(key)) {
                V oldValue = pair.second();

                this.table[index].set(i,
                        new KeyValuePair<>(key, value));

                return oldValue;
            }
        }

        if (this.table[index].length() == MAX_BUCKET_SIZE) {
            this.rehash();
            return this.put(key, value);
        }

        this.table[index].insert(
                this.table[index].length(),
                new KeyValuePair<>(key, value));

        this.size++;

        return null;
    }

    /**
     * Remove a key and its value from the map.
     *
     * @param key the key to remove
     * @return the removed value or null if not found
     */
    @Override
    public V remove(K key) {
        int index = this.hash(key);

        for (int i = 0; i < this.table[index].length(); i++) {
            KeyValuePair<K, V> pair = this.table[index].at(i);

            if (pair.first().equals(key)) {
                V oldValue = pair.second();

                this.table[index].delete(i);
                this.size--;

                return oldValue;
            }
        }

        return null;
    }

    /**
     * Resize the hash table and add all items again.
     */
    @SuppressWarnings("unchecked")
    private void rehash() {
        Vector<KeyValuePair<K, V>>[] oldTable = this.table;

        this.table = (Vector<KeyValuePair<K, V>>[])
                new Vector[oldTable.length * 2 + 1];

        for (int i = 0; i < this.table.length; i++) {
            this.table[i] = new Vector<>();
        }

        this.size = 0;

        for (int i = 0; i < oldTable.length; i++) {
            for (int j = 0; j < oldTable[i].length(); j++) {
                KeyValuePair<K, V> pair = oldTable[i].at(j);

                this.put(pair.first(), pair.second());
            }
        }
    }

    /**
     * Return an iterator for all key-value pairs.
     *
     * @return an iterator for this map
     */
    @Override
    public Iterator<OrderedPair<K, V>> iterator() {
        return new Iterator<OrderedPair<K, V>>() {

            private int bucket = 0;
            private int index = 0;

            @Override
            public boolean hasNext() {
                while (bucket < table.length) {
                    if (index < table[bucket].length()) {
                        return true;
                    }

                    bucket++;
                    index = 0;
                }

                return false;
            }

            @Override
            public OrderedPair<K, V> next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }

                return table[bucket].at(index++);
            }
        };
    }

    /**
     * Run validation tests.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Map.validate(new HashMap<String, Integer>());

        HashMap<Integer, Integer> map = new HashMap<>();

        // Add items to test rehashing.
        for (int i = 0; i < 100; i++) {
            map.put(i * 10, i);
        }

        // Check that all items are still correct.
        for (int i = 0; i < 100; i++) {
            assert map.contains(i * 10);
            assert map.get(i * 10).equals(i);
        }

        assert map.length() == 100;

        System.out.println("HashMap passes all tests.");
    }
}
