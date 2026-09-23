package pract2;

public class ReverseArray {
    public static void main(String[] args) {
        String[] array = {"1", "2", "3", "4", "5"};
        printArray(array);
        for (int i = 0; i < array.length / 2; i++) {
            int pairIndex = array.length - 1 - i;
            String temp = array[i];
            array[i] = array[pairIndex];
            array[pairIndex] = temp;
        }
        printArray(array);
    }
    public static void printArray(String[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}