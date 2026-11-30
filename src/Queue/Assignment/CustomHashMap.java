package Queue.Assignment;

import java.util.Objects;

// Custom HashMap using an array of linked lists (separate chaining)
public class CustomHashMap<K, V> {

    private static class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private static final int INITIAL_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    private Node<K, V>[] table;
    private int size;

    @SuppressWarnings("unchecked")
    public CustomHashMap() {
        table = (Node<K, V>[]) new Node[INITIAL_CAPACITY];
    }

    private int indexFor(Object key, int length) {
        if (key == null) return 0;
        return (key.hashCode() & 0x7fffffff) % length;
    }

    // Insert or update
    public void put(K key, V value) {
        int i = indexFor(key, table.length);
        for (Node<K, V> n = table[i]; n != null; n = n.next) {
            if (Objects.equals(n.key, key)) {
                n.value = value; // key exists -> update
                return;
            }
        }
        Node<K, V> node = new Node<>(key, value);
        node.next = table[i];
        table[i] = node;
        size++;

        if (size > table.length * LOAD_FACTOR) {
            resize();
        }
    }

    // Retrieve (null if absent)
    public V get(K key) {
        int i = indexFor(key, table.length);
        for (Node<K, V> n = table[i]; n != null; n = n.next) {
            if (Objects.equals(n.key, key)) return n.value;
        }
        return null;
    }

    public boolean containsKey(K key) {
        int i = indexFor(key, table.length);
        for (Node<K, V> n = table[i]; n != null; n = n.next) {
            if (Objects.equals(n.key, key)) return true;
        }
        return false;
    }

    // Delete; returns true if the key was found
    public boolean remove(K key) {
        int i = indexFor(key, table.length);
        Node<K, V> prev = null;
        for (Node<K, V> n = table[i]; n != null; prev = n, n = n.next) {
            if (Objects.equals(n.key, key)) {
                if (prev == null) table[i] = n.next;
                else prev.next = n.next;
                size--;
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Node<K, V>[] old = table;
        Node<K, V>[] bigger = (Node<K, V>[]) new Node[old.length * 2];
        for (Node<K, V> head : old) {
            for (Node<K, V> n = head; n != null; ) {
                Node<K, V> next = n.next;
                int i = indexFor(n.key, bigger.length);
                n.next = bigger[i];
                bigger[i] = n;
                n = next;
            }
        }
        table = bigger;
    }

    public static void main(String[] args) {
        CustomHashMap<String, Integer> map = new CustomHashMap<>();
        map.put("apple", 10);
        map.put("banana", 20);
        map.put("cherry", 30);
        map.put("apple", 15); // update

        System.out.println("apple  -> " + map.get("apple"));          // 15
        System.out.println("banana -> " + map.get("banana"));         // 20
        System.out.println("Size: " + map.size());                    // 3
        System.out.println("Removed banana? " + map.remove("banana")); // true
        System.out.println("banana -> " + map.get("banana"));         // null
        System.out.println("Size: " + map.size());                    // 2
    }
}
