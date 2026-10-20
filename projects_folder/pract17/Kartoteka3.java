package pract17;

import java.util.*;

class Node3 {
    Student data; Node3 next;
    Node3(Student s) { data = s; }
}

class StudentList3 {
    private Node3 head;
    private int size3 = 0;

    void add3(Student s) {
        Node3 n = new Node3(s);
        if (head == null) { head = n; n.next = n; }
        else { n.next = head.next; head.next = n; head = n; }
        size3++;
        System.out.println("Added");
    }

    void remove3(String name) {
        if (head == null) { System.out.println("Empty"); return; }
        if (head == head.next && head.data.name.equalsIgnoreCase(name)) { head = null; size3--; System.out.println("Deleted"); return; }
        Node3 curr = head.next, prev = head;
        do {
            if (curr.data.name.equalsIgnoreCase(name)) {
                prev.next = curr.next;
                if (curr == head) head = prev;
                size3--;
                System.out.println("Deleted");
                return;
            }
            prev = curr; curr = curr.next;
        } while (curr != head.next);
        System.out.println("Not found");
    }

    void printAll3() {
        if (head == null) { System.out.println("Empty"); return; }
        System.out.println("\nStudents");
        Node3 curr = head.next;
        do { curr.data.print(); curr = curr.next; } while (curr != head.next);
    }

    void clear3() { head = null; size3 = 0; System.out.println("Cleaned"); }
    int size3() { return size3; }
}

public class Kartoteka3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        StudentList3 db = new StudentList3();
        int choice;
        do {
            System.out.println("\n1.Add  2.Delete  3.Show  4.Clean  5.Size  0.Exit\nChoice:");
            choice = s.nextInt();
            switch (choice) {
                case 1: Student st = new Student(); st.read(s); db.add3(st); break;
                case 2: System.out.print("Name: "); db.remove3(s.next()); break;
                case 3: db.printAll3(); break;
                case 4: db.clear3(); break;
                case 5: System.out.println("Total: " + db.size3()); break;
            }
        } while (choice != 0);
    }
}