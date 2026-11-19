package pract22;

public class ArrayQueueModule {
    private static final int CAPACITY = 10;
    private static Object[] elements = new Object[CAPACITY];
    private static int head = 0;
    private static int size = 0;

    public static void enqueue(Object element) {
        if (element == null) throw new IllegalArgumentException("Элемент не может быть null");
        if (size == CAPACITY) throw new IllegalStateException("Очередь переполнена");
        elements[(head + size) % CAPACITY] = element;
        size++;
    }
    public static Object element() {
        if (size == 0) throw new IllegalStateException("Очередь пуста");
        return elements[head];
    }
    public static Object dequeue() {
        if (size == 0) throw new IllegalStateException("Очередь пуста");
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % CAPACITY;
        size--;
        return result;
    }
    public static int size() { return size; }
    public static boolean isEmpty() { return size == 0; }

    public static void clear() {
        for (int i = 0; i < size; i++)
            elements[(head + i) % CAPACITY] = null;
        head = 0;
        size = 0;
    }
    public static void main(String[] args) {
        enqueue("A"); enqueue("B"); enqueue("C");
        System.out.println("Размер: " + size());
        System.out.println("Первый: " + element());
        System.out.println("Удалён: " + dequeue());
        System.out.println("Размер: " + size());
        clear();
        System.out.println("Пусто: " + isEmpty());
    }
}