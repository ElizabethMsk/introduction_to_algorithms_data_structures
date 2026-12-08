package pract28;

import java.util.*;

public class MapTask {

    public static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Петр");
        map.put("Сидоров", "Иван");
        map.put("Кузнецов", "Алексей");
        map.put("Смирнов", "Петр");
        map.put("Попов", "Иван");
        map.put("Васильев", "Дмитрий");
        map.put("Новиков", "Алексей");
        map.put("Морозов", "Петр");
        map.put("Волков", "Иван");
        return map;
    }

    public static int getSameFirstNameCount(HashMap<String, String> map) {
        Map<String, Integer> nameCount = new HashMap<>();
        for (String name : map.values()) {
            nameCount.put(name, nameCount.getOrDefault(name, 0) + 1);
        }
        int count = 0;
        for (int v : nameCount.values()) if (v > 1) count += v;
        return count;
    }

    public static int getSameLastNameCount(HashMap<String, String> map) {
        Map<String, Integer> lastNameCount = new HashMap<>();
        for (String lastName : map.keySet()) {
            lastNameCount.put(lastName, lastNameCount.getOrDefault(lastName, 0) + 1);
        }
        int count = 0;
        for (int v : lastNameCount.values()) if (v > 1) count += v;
        return count;
    }

    public static void main(String[] args) {
        HashMap<String, String> map = createMap();
        System.out.println("Людей с одинаковыми именами: " + getSameFirstNameCount(map));
        System.out.println("Людей с одинаковыми фамилиями: " + getSameLastNameCount(map));
    }
}