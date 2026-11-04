package pract19;

import java.util.Arrays;

class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}
class Student implements Comparable<Student> {
    String name;
    double gpa;
    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }
    @Override
    public int compareTo(Student other) {
        return Double.compare(this.gpa, other.gpa);
    }
    @Override
    public String toString() {
        return name + " | GPA: " + gpa;
    }
}
class StudentManager {
    Comparable[] students;

    public StudentManager(Comparable[] students) {
        this.students = students;
    }
    public void sortStudents() {
        Arrays.sort(students);
        System.out.println("Список отсортирован по GPA.");
    }
    public Student findByName(String name) throws StudentNotFoundException {
        for (Comparable obj : students) {
            Student s = (Student) obj; // приводим интерфейс к классу
            if (s.name.equalsIgnoreCase(name)) {
                return s;
            }
        }
        throw new StudentNotFoundException("Студент '" + name + "' не найден в базе!");
    }
}
public class StudentSearch {
    public static void main(String[] args) {
        Comparable[] students = {
                new Student("Иванов Иван", 4.5),
                new Student("Петров Петр", 3.8),
                new Student("Сидорова Анна", 4.9)
        };
        StudentManager manager = new StudentManager(students);
        manager.sortStudents();
        System.out.println("\nОтсортированный список:");
        for (Comparable s : students) {
            System.out.println(s);
        }
        System.out.println("\n--- Поиск ---");
        try {
            Student found = manager.findByName("Иванов Иван");
            System.out.println("Найден: " + found);
            manager.findByName("Смирнов Алексей");
        } catch (StudentNotFoundException e) {
            System.out.println("Ошибка поиска: " + e.getMessage());
        }
    }
}