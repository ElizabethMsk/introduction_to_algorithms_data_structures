package pract17;

import java.util.*;

class Node {
    Student data;
    Node prev, next;
    Node(Student s) { data = s; prev = null; next = null; }
}

class StudentList2 {
    private Node head, tail;
    private int size2 = 0;

    void add2(Student s) {
        Node n = new Node(s);
        if (head == null) { head = tail = n; }
        else { tail.next = n; n.prev = tail; tail = n; }
        size2++;
        System.out.println("Added");
    }

    void remove2(String name) {
        for (Node n = head; n != null; n = n.next) {
            if (n.data.name.equalsIgnoreCase(name)) {
                if (n.prev != null) n.prev.next = n.next; else head = n.next;
                if (n.next != null) n.next.prev = n.prev; else tail = n.prev;
                size2--;
                System.out.println("Deleted");
                return;
            }
        }
        System.out.println("Not found");
    }

    void printAll2() {
        System.out.println(head == null ? "Empty list" : "\nStudents");
        for (Node n = head; n != null; n = n.next) n.data.print();
    }

    void clear2() { head = tail = null; size2 = 0; System.out.println("Cleaned"); }
    int size2() { return size2; }
    boolean isEmpty2() { return head == null; }
}

public class Kartoteka2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        StudentList2 db = new StudentList2();
        int choice;

        do {
            System.out.println("\n1.Add  2.Delete  3.Show  4.Clean  5.Size  0.Exit\nChoice:");
            choice = s.nextInt();

            switch (choice) {
                case 1: Student st = new Student(); st.read(s); db.add2(st); break;
                case 2: System.out.print("Name: "); db.remove2(s.next()); break;
                case 3: db.printAll2(); break;
                case 4: db.clear2(); break;
                case 5: System.out.println("Total: " + db.size2()); break;
            }
        } while (choice != 0);
    }
}