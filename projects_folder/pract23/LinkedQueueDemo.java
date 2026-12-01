package pract23;

interface Queue {
    void enqueue(Object e); Object element(); Object dequeue();
    int size(); boolean isEmpty(); void clear();
}

abstract class AbstractQueue implements Queue {
    protected int size = 0;
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public void clear() { size = 0; }
}

class Node {
    Object data; Node next;
    Node(Object data) { this.data = data; }
}

class LinkedQueue extends AbstractQueue {
    private Node head, tail;
    public void enqueue(Object e) {
        Node n = new Node(e);
        if (tail == null) head = tail = n;
        else { tail.next = n; tail = n; }
        size++;
    }
    public Object element() {
        if (isEmpty()) throw new IllegalStateException("Пуста");
        return head.data;
    }
    public Object dequeue() {
        if (isEmpty()) throw new IllegalStateException("Пуста");
        Object res = head.data;
        if ((head = head.next) == null) tail = null;
        size--; return res;
    }
    public void clear() { head = tail = null; super.clear(); }
}

public class LinkedQueueDemo {
    public static void main(String[] args) {
        Queue q = new LinkedQueue();
        q.enqueue(1); q.enqueue(2); q.enqueue(3);
        System.out.println("Первый: " + q.element());
        System.out.println("Удалён: " + q.dequeue());
        System.out.println("Размер: " + q.size());
    }
}