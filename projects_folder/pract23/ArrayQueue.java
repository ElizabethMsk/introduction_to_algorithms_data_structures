package pract23;

public class ArrayQueue {
    private static final int CAPACITY = 10;
    private Object[] elements = new Object[CAPACITY];
    private int head = 0, size = 0;

    public void enqueue(Object e) {
        if (size == CAPACITY) throw new IllegalStateException("Переполнена");
        elements[(head + size) % CAPACITY] = e; size++;
    }
    public Object element() {
        if (size == 0) throw new IllegalStateException("Пуста");
        return elements[head];
    }
    public Object dequeue() {
        if (size == 0) throw new IllegalStateException("Пуста");
        Object res = elements[head]; elements[head] = null;
        head = (head + 1) % CAPACITY; size--; return res;
    }
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public void clear() {
        for (int i = 0; i < size; i++) elements[(head + i) % CAPACITY] = null;
        head = 0; size = 0;
    }
    public static void main(String[] args) {
        ArrayQueue q = new ArrayQueue();
        q.enqueue("X"); q.enqueue("Y"); q.enqueue("Z");
        System.out.println("Размер: " + q.size());
        System.out.println("Первый: " + q.element());
        System.out.println("Удалён: " + q.dequeue());
        q.clear();
        System.out.println("Пусто: " + q.isEmpty());
    }
}