// #V1
public class MyHashTable<K, V> {
    private class HashNode<K, V> {
        K key; V value; HashNode<K, V> next;
        public HashNode(K key, V value) { this.key = key; this.value = value; }
    }

    private HashNode<K, V>[] chainArray;
    private int M = 11; // Default chains
    private int size;

    public MyHashTable() { chainArray = (HashNode<K, V>[]) new HashNode[M]; }
    public MyHashTable(int M) { this.M = M; chainArray = (HashNode<K, V>[]) new HashNode[M]; }

    private int hash(K key) { return Math.abs(key.hashCode()) % M; }

    public void put(K key, V value) {
        int index = hash(key);
        HashNode<K, V> head = chainArray[index];
        while (head != null) {
            if (head.key.equals(key)) { head.value = value; return; }
            head = head.next;
        }
        size++;
        HashNode<K, V> newNode = new HashNode<>(key, value);
        newNode.next = chainArray[index];
        chainArray[index] = newNode;
    }

    public V get(K key) {
        for (HashNode<K, V> head = chainArray[hash(key)]; head != null; head = head.next)
            if (head.key.equals(key)) return head.value;
        return null;
    }

    public V remove(K key) {
        int index = hash(key);
        HashNode<K, V> head = chainArray[index], prev = null;
        while (head != null) {
            if (head.key.equals(key)) break;
            prev = head; head = head.next;
        }
        if (head == null) return null;
        size--;
        if (prev != null) prev.next = head.next;
        else chainArray[index] = head.next;
        return head.value;
    }

    public boolean contains(V value) {
        for (int i = 0; i < M; i++)
            for (HashNode<K, V> head = chainArray[i]; head != null; head = head.next)
                if (head.value.equals(value)) return true;
        return false;
    }

    public K getKey(V value) {
        for (int i = 0; i < M; i++)
            for (HashNode<K, V> head = chainArray[i]; head != null; head = head.next)
                if (head.value.equals(value)) return head.key;
        return null;
    }

    public void printBucketSizes() {
        for (int i = 0; i < M; i++) {
            int count = 0;
            for (HashNode<K, V> temp = chainArray[i]; temp != null; temp = temp.next) count++;
            System.out.println("Bucket " + i + ": " + count + " elements");
        }
    }
}