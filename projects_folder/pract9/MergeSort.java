package pract9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeSort {

    public static List<Student> merge(List<Student> l1, List<Student> l2) {
        List<Student> merged = new ArrayList<>(l1);
        merged.addAll(l2);
        mergeSort(merged);
        return merged;
    }
    private static void mergeSort(List<Student> list) {
        if (list.size() <= 1) return;

        int mid = list.size() / 2;
        List<Student> left = new ArrayList<>(list.subList(0, mid));
        List<Student> right = new ArrayList<>(list.subList(mid, list.size()));

        mergeSort(left);
        mergeSort(right);
        merge(list, left, right);
    }
    private static void merge(List<Student> list, List<Student> left, List<Student> right) {
        int i = 0, j = 0, k = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).getGpa() >= right.get(j).getGpa()) {
                list.set(k++, left.get(i++));
            } else {
                list.set(k++, right.get(j++));
            }
        }

        while (i < left.size()) list.set(k++, left.get(i++));
        while (j < right.size()) list.set(k++, right.get(j++));
    }

    public static void main(String[] args) {
        List<Student> list1 = Arrays.asList(
                new Student(101, 4.5, "Sun"),
                new Student(102, 3.8, "Earth"),
                new Student(103, 4.9, "Moon")
        );

        List<Student> list2 = Arrays.asList(
                new Student(104, 4.2, "Starmen"),
                new Student(105, 4.7, "Alien"),
                new Student(106, 3.5, "Ufo")
        );

        System.out.println("List1");
        for (Student s : list1) System.out.println(s);
        System.out.println("\nList2");
        for (Student s : list2) System.out.println(s);
        List<Student> merged = merge(list1, list2);
        System.out.println("\nAfter merge sorting (GPA)");
        for (Student s : merged) System.out.println(s);
    }
}