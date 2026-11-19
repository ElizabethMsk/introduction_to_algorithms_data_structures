package pract23;

public class ArrayQueueADT {
    private static final int CAPACITY = 10;

    public static void enqueue(Object[] q, int[] s, Object e) {
        if (s[0] == CAPACITY) throw new IllegalStateException("Переполнена");
        q[(s[1] + s[0]) % CAPACITY] = e; s[0]++;
    }
    public static Object element(Object[] q, int[] s) {
        if (s[0] == 0) throw new IllegalStateException("Пуста");
        return q[s[1]];
    }
    public static Object dequeue(Object[] q, int[] s) {
        if (s[0] == 0) throw new IllegalStateException("Пуста");
        Object res = q[s[1]]; q[s[1]] = null;
        s[1] = (s[1] + 1) % CAPACITY; s[0]--; return res;
    }
    public static int size(int[] s) { return s[0]; }
    public static boolean isEmpty(int[] s) { return s[0] == 0; }
    public static void clear(Object[] q, int[] s) {
        for (int i = 0; i < s[0]; i++) q[(s[1] + i) % CAPACITY] = null;
        s[0] = 0; s[1] = 0;
    }
    public static void main(String[] args) {
        Object[] q = new Object[CAPACITY]; int[] s = {0, 0};
        enqueue(q, s, "A"); enqueue(q, s, "B"); enqueue(q, s, "C");
        System.out.println("Размер: " + size(s));
        System.out.println("Первый: " + element(q, s));
        System.out.println("Удалён: " + dequeue(q, s));
        clear(q, s);
        System.out.println("Пусто: " + isEmpty(s));
    }
}