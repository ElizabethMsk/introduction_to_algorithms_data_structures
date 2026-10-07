package pract9;
import java.util.Comparator;
import java.util.Arrays;

public class SortingStudentsByGPA implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        if (s2.getGpa() > s1.getGpa()) {
            return 1;
        } else if (s2.getGpa() < s1.getGpa()) {
            return -1;
        } else {
            return 0;
        }}
    public void quickSort(Student[] arr) {
        if (arr.length > 0) {
            sort(arr, 0, arr.length - 1);
        }
    }
    private void swap(Student[] arr, int i, int j) {
        Student temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    private int partition(Student[] arr, int low, int high) {
        Student pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (compare(arr[j], pivot) <= 0) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }
    private void sort(Student[] arr, int low, int high) {
        if (low < high) {
            int p = partition(arr, low, high);
            sort(arr, low, p - 1);
            sort(arr, p + 1, high);
        }
    }


    public static void main(String[] args) {
        Student[] students = {
                new Student(103, 3.5, "Ann"),
                new Student(101, 4.0, "Iris"),
                new Student(102, 3.8, "Natti"),
                new Student(104, 3.2, "Bob")
        };
        SortingStudentsByGPA sorter = new SortingStudentsByGPA();
        sorter.quickSort(students);
        System.out.println(Arrays.toString(students));
    }
}