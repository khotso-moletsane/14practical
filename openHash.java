public class openHash {

    private static class Node {
        String key;
        String value;
        boolean deleted;

        Node(String k, String v) {
            key = k;
            value = v;
            deleted = false;
        }
    }

    private Node[] table;
    private int m;
    private int size;

    public openHash(int capacity) {
        m = capacity;
        table = new Node[m + 1];
        size = 0;
    }

    public boolean isFull() {
        return size == m;
    }

    public int hash(String key) {
        return Math.abs(key.hashCode()) % m + 1;
    }

    // Insertion method
    public void insert(String key, String value) {
        if (isFull())
            return;
        int i = hash(key);

        while (table[i] != null && !table[i].deleted) {
            if (table[i].key.equals(key)) {
                table[i].value = value;
                return;
            }
            i = (i % m) + 1;
        }
        table[i] = new Node(key, value);
        size++;
    }

    // Lookup method
    public String lookup(String key) {
        int i = hash(key);

        while (table[i] != null) {
            if (!table[i].deleted && table[i].key.equals(key))
                return table[i].value;
            i = (i % m) + 1;
        }
        return null;
    }

    // Removal method
    public String remove(String key) {
        int i = hash(key);

        while (table[i] != null) {
            if (!table[i].deleted && table[i].key.equals(key)) {
                table[i].deleted = true;
                size--;
                return table[i].value;
            }
            i = (i % m) + 1;
        }
        return null;
    }

    // Utility methods
    public boolean isEmpty() {
        return size == 0;
    }
    public boolean isInTable(String key) {
        return lookup(key) != null;
    }
    
}
