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

}