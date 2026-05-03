// #V1
import java.util.*;

public class BST<K extends Comparable<K>, V> implements Iterable<BST<K, V>.Node> {
    private Node root;
    private int size = 0;

    public class Node {
        K key; V val; Node left, right;
        public Node(K key, V val) { this.key = key; this.val = val; }
        public K getKey() { return key; }
        public V getValue() { return val; }
    }

    public void put(K key, V val) { root = put(root, key, val); }
    private Node put(Node curr, K key, V val) {
        if (curr == null) { size++; return new Node(key, val); }
        int cmp = key.compareTo(curr.key);
        if (cmp < 0) curr.left = put(curr.left, key, val);
        else if (cmp > 0) curr.right = put(curr.right, key, val);
        else curr.val = val;
        return curr;
    }

    public V get(K key) {
        Node curr = root;
        while (curr != null) {
            int cmp = key.compareTo(curr.key);
            if (cmp < 0) curr = curr.left;
            else if (cmp > 0) curr = curr.right;
            else return curr.val;
        }
        return null;
    }

    public int size() { return size; }

    @Override
    public Iterator<Node> iterator() {
        List<Node> list = new ArrayList<>();
        inOrder(root, list);
        return list.iterator();
    }

    private void inOrder(Node node, List<Node> list) {
        if (node == null) return;
        inOrder(node.left, list);
        list.add(node);
        inOrder(node.right, list);
    }
}
