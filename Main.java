// #V1
public class Main {
    public static void main(String[] args) {
        // 1. MyHashTable тексеру
        MyHashTable<MyTestingClass, String> table = new MyHashTable<>(100);
        for (int i = 0; i < 10000; i++) {
            table.put(new MyTestingClass(i, "User" + i), "Data" + i);
        }
        table.printBucketSizes();

        // 2. BST тексеру
        BST<Integer, String> tree = new BST<>();
        tree.put(10, "Ten");
        tree.put(5, "Five");
        tree.put(15, "Fifteen");

        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }
    }
}