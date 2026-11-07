package pract21;
import java.util.*;

public class Task5 {

    @SafeVarargs
    public static <T> List<T> newArrayList(T... items) {
        return new ArrayList<>(Arrays.asList(items));
    }

    @SafeVarargs
    public static <T> Set<T> newHashSet(T... items) {
        return new HashSet<>(Arrays.asList(items));
    }

    public static <K, V> Map<K, V> newHashMap(K key, V value) {
        Map<K, V> map = new HashMap<>();
        map.put(key, value);
        return map;
    }

    public static void main(String[] args) {
        System.out.println("List: " + newArrayList("A", "B", "C"));
        System.out.println("Set: " + newHashSet(1, 2, 3, 3));
        System.out.println("Map: " + newHashMap("Цена", 99.9));
    }
}