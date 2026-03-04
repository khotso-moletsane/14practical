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

}
