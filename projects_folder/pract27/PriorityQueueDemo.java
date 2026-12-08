package pract27;

import java.util.TreeSet;

public class PriorityQueueDemo {
    static class Task implements Comparable<Task> {
        String name;
        int priority;
        Task(String name, int priority) { this.name = name; this.priority = priority; }
        public int compareTo(Task o) { return Integer.compare(o.priority, this.priority); }
        public String toString() { return name + " (prio=" + priority + ")"; }
    }

    public static void main(String[] args) {
        TreeSet<Task> queue = new TreeSet<>();

        queue.add(new Task("Task1", 5));
        queue.add(new Task("Task2", 1));
        queue.add(new Task("Task3", 9));
        queue.add(new Task("Task4", 3));
        queue.add(new Task("Task5", 7));
        queue.add(new Task("Task6", 2));
        queue.add(new Task("Task7", 8));
        queue.add(new Task("Task8", 4));
        queue.add(new Task("Task9", 6));
        queue.add(new Task("Task10", 10));

        System.out.println("Очередь с приоритетом (по убыванию):");
        for (Task t : queue) System.out.println(t);

        System.out.println("\nИзвлекаем 3 элемента с наивысшим приоритетом:");
        for (int i = 0; i < 3; i++) {
            Task t = queue.pollFirst();
            System.out.println("Извлечено: " + t);
        }
    }
}