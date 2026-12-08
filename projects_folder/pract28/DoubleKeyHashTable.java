package pract28;

import java.util.HashMap;

public class DoubleKeyHashTable {

    public static int hash(Double key, int size) {
        long bits = Double.doubleToLongBits(key);
        int hash = (int) (bits ^ (bits >>> 32));
        return Math.abs(hash % size);
    }

    public static void main(String[] args) {
        HashMap<Double, String> map = new HashMap<>();

        map.put(3.14, "Pi");
        map.put(2.71, "E");
        map.put(1.41, "Sqrt2");
        map.put(1.73, "Sqrt3");
        map.put(0.577, "Euler-Mascheroni");
        map.put(1.618, "Golden ratio");
        map.put(2.236, "Sqrt5");
        map.put(2.449, "Sqrt6");
        map.put(2.645, "Sqrt7");
        map.put(2.828, "Sqrt8");

        System.out.println("Хеш-таблица с вещественными ключами:");
        for (Double key : map.keySet()) {
            System.out.println("Ключ: " + key + " -> Хеш: " + hash(key, 16) + " -> Значение: " + map.get(key));
        }

        System.out.println("\nПоиск по ключу 3.14: " + map.get(3.14));
        System.out.println("Поиск по ключу 1.618: " + map.get(1.618));
    }
}