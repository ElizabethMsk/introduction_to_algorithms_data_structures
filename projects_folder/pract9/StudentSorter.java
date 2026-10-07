package pract9;

import java.util.Arrays;

public class StudentSorter {
    public static void insertionSortByID(Student[] students) {
        for (int i = 1; i < students.length; i++) {
            Student key = students[i];
            int j = i - 1;
            while ((j>=0) &&( students[j].getiDNumber()> key.getiDNumber())) {
                students[j + 1] = students[j];
                j--;
            }
            students[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        Student[] students = {
                new Student(103, 3.5, "Ann"),
                new Student(101, 4.0, "Iris"),
                new Student(102, 3.8, "Natti")
        };

        System.out.println("Before " + Arrays.toString(students));
        insertionSortByID(students);

        System.out.println("After " + Arrays.toString(students));
    }
}
