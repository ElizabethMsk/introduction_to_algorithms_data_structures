package pract27;

import java.util.LinkedList;

public class HashTable {
    private static final int SIZE = 10;
    private LinkedList<Entry>[] table;

    static class Entry {
        String key, value;
        Entry(String key, String value) { this.key = key; this.value = value; }
    }

    public static int hashtabHash(String key) {
        int hash = 0;
        for (char c : key.toCharArray()) hash += c;
        return Math.abs(hash % SIZE);
    }

    public void hashtabInit() {
        table = new LinkedList[SIZE];
        for (int i = 0; i < SIZE; i++) table[i] = new LinkedList<>();
    }

    public void hashtabAdd(String key, String value) {
        int idx = hashtabHash(key);
        for (Entry e : table[idx]) {
            if (e.key.equals(key)) { e.value = value; return; }
        }
        table[idx].add(new Entry(key, value));
    }

    public String hashtabLookup(String key) {
        int idx = hashtabHash(key);
        for (Entry e : table[idx]) if (e.key.equals(key)) return e.value;
        return null;
    }

    public boolean hashtabDelete(String key) {
        int idx = hashtabHash(key);
        return table[idx].removeIf(e -> e.key.equals(key));
    }

    public static void main(String[] args) {
        HashTable ht = new HashTable();
        ht.hashtabInit();

        String[] keys = {"apple", "banana", "cherry", "date", "elderberry",
                "fig", "grape", "honeydew", "kiwi", "lemon"};
        String[] vals = {"red", "yellow", "red", "brown", "purple",
                "green", "purple", "green", "brown", "yellow"};
        for (int i = 0; i < 10; i++) ht.hashtabAdd(keys[i], vals[i]);

        System.out.println("apple = " + ht.hashtabLookup("apple"));
        System.out.println("kiwi = " + ht.hashtabLookup("kiwi"));
        System.out.println("Удалили banana: " + ht.hashtabDelete("banana"));
        System.out.println("banana после удаления: " + ht.hashtabLookup("banana"));
    }
}