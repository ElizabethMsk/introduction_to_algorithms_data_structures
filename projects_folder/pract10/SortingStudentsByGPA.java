package pract10;
import java.util.Arrays;
import java.util.Comparator;
public class SortingStudentsByGPA implements Comparator<Student> {
    private Student[] students;
    public void setArray() {
        students = new Student[]{
                new Student("Ann", "Smith", "CS", 2, "IT-201"),
                new Student("Iris", "Jones", "Math", 4, "M-401"),
                new Student("Natti", "Brown", "Physics", 1, "P-101"),
                new Student("Bob", "Wilson", "CS", 3, "IT-301"),
                new Student("Charlie", "Davis", "Math", 2, "M-201")
        };}
    public void outArray() {
        if (students == null) { System.out.println("Empty!"); return; }
        for (Student s : students) System.out.println(s);}
    @Override
    public int compare(Student s1, Student s2) {
        return Integer.compare(s2.getYear(), s1.getYear());}
    public void quicksort() {
        if (students != null) qsSort(0, students.length - 1);}
    private void qsSort(int low, int high) {
        if (low < high) {
            int p = partition(low, high);
            qsSort(low, p - 1);
            qsSort(p + 1, high);}}
    private int partition(int low, int high) {
        Student pivot = students[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (compare(students[j], pivot) <= 0) swap(++i, j);
        }
        swap(i + 1, high);
        return i + 1;}
    public void mergeSort() {
        if (students != null) msSort(0, students.length - 1);}
    private void msSort(int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            msSort(left, mid);
            msSort(mid + 1, right);
            merge(left, mid, right);}}
    private void merge(int left, int mid, int right) {
        Student[] temp = new Student[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            temp[k++] = compare(students[i], students[j]) <= 0 ? students[i++] : students[j++];}
        while (i <= mid) temp[k++] = students[i++];
        while (j <= right) temp[k++] = students[j++];
        System.arraycopy(temp, 0, students, left, temp.length);
    }
    public void sortByName() {
        if (students != null) {
            Arrays.sort(students, (s1, s2) -> s1.getFirstName().compareTo(s2.getFirstName()));}}
    private void swap(int i, int j) {
        Student temp = students[i];
        students[i] = students[j];
        students[j] = temp;}
    public static void main(String[] args) {
        SortingStudentsByGPA sorter = new SortingStudentsByGPA();
        sorter.setArray();
        System.out.println("Before:");
        sorter.outArray();
        sorter.quicksort();
        System.out.println("QuickSort:");
        sorter.outArray();
        sorter.setArray();
        sorter.mergeSort();
        System.out.println("MergeSort:");
        sorter.outArray();
        sorter.setArray();
        sorter.sortByName();
        System.out.println("Name");
        sorter.outArray();
    }
}