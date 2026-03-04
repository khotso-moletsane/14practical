public class chainedHash {

    private static class Node {
        String key;
        String value;
        Node next;

        Node(String k, String v) {
            key = k;
            value = v;
            next = null;
        }
    }

    private Node[] table;
    private int m;
    private int size;

    public chainedHash(int capacity) {
        m = capacity;
        table = new Node[m + 1];
        size = 0;
    }

    public int hash(String key) {
        return Math.abs(key.hashCode()) % m + 1;
    }

    // Insertion method
    public void insert(String key, String value) {
        int i = hash(key);
        Node head = table[i];
        Node current = head;

        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        Node newNode = new Node(key, value);
        newNode.next = head;
        table[i] = newNode;
        size++;
    }

    // Lookup method
    public String lookup(String key) {
        int i = hash(key);
        Node current = table[i];

        while (current != null) {
            if (current.key.equals(key))
                return current.value;
            current = current.next;
        }
        return null;
    }

    // Remove method
    public String remove(String key) {
        int i = hash(key);
        Node current = table[i];
        Node previous = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null)
                    table[i] = current.next;
                else
                    previous.next = current.next;
                size--;
                return current.value;
            }
            previous = current;
            current = current.next;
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