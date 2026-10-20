package pract17;

import java.util.*;

class Student {
    String name, group; int age;
    void read(Scanner s) {
        System.out.print("Name: "); name = s.next();
        System.out.print("Age: "); age = s.nextInt();
        System.out.print("Group: "); group = s.next();
    }
    void print() { System.out.println(name + ", " + age + " years, group " + group); }
}

class StudentList {
    private List<Student> list = new ArrayList<>();

    void add(Student s) { list.add(s); System.out.println("Added"); }

    void remove(String name) {
        boolean ok = list.removeIf(s -> s.name.equalsIgnoreCase(name));
        System.out.println(ok ? "Deleted" : "Not found");
    }

    void printAll() {
        System.out.println(list.isEmpty() ? "Empty list" : "\nStudents");
        list.forEach(Student::print);
    }

    void clear() { list.clear(); System.out.println("Cleaned"); }
    int size() { return list.size(); }
}

public class Kartoteka {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        StudentList db = new StudentList();
        int choice;

        do {
            System.out.println("\n1.Add  2.Delete  3.Show  4.Clean  5.Size  0.Exit\nВыбор:");
            choice = s.nextInt();

            switch (choice) {
                case 1: Student st = new Student(); st.read(s); db.add(st); break;
                case 2: System.out.print("Name: "); db.remove(s.next()); break;
                case 3: db.printAll(); break;
                case 4: db.clear(); break;
                case 5: System.out.println("Total: " + db.size()); break;
            }
        } while (choice != 0);
    }
}