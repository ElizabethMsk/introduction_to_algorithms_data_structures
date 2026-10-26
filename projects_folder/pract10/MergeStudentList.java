package pract10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
public class MergeStudentList {
    public static void main(String[] args) {
        List<Student> list1 = new ArrayList<>();
        list1.add(new Student("Charlie", "Davis", "Math", 2, "M-201"));
        list1.add(new Student("Ann", "Smith", "CS", 2, "IT-201"));
        list1.add(new Student("Bob", "Wilson", "CS", 3, "IT-301"));
        List<Student> list2 = new ArrayList<>();
        list2.add(new Student("Natti", "Brown", "Physics", 1, "P-101"));
        list2.add(new Student("Iris", "Jones", "Math", 4, "M-401"));
        List<Student> merged = new ArrayList<>(list1);
        merged.addAll(list2);
        System.out.println("Before:");
        merged.forEach(System.out::println);
        merged.sort((s1, s2) -> s1.getFirstName().compareTo(s2.getFirstName()));
        System.out.println("\nAfter sorting by name:");
        merged.forEach(System.out::println);
        merged.sort((s1, s2) -> Integer.compare(s2.getYear(), s1.getYear()));
        System.out.println("\nAfter sorting by year:");
        merged.forEach(System.out::println);
    }
}