package pract28;

import java.util.*;

public class ExampleSortSet {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("geeks");
        set.add("practice");
        set.add("contribute");
        set.add("ide");
        System.out.println("Original HashSet: " + set);

        TreeSet<String> sorted = new TreeSet<>(set);
        System.out.println("Sorted (TreeSet): " + sorted);
    }
}