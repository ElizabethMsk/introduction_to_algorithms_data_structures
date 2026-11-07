package pract21;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task1 {
    public static <E> List<E> arrayToList(E[] array) {
        List<E> list = new ArrayList<>();
        for (E item : array) {
            list.add(item);
        }
        return list;
    }

    public static void main(String[] args) {
        String[] strArray = {"Java", "Python", "C++"};
        Integer[] intArray = {1, 2, 3};

        List<String> strList = arrayToList(strArray);
        List<Integer> intList = arrayToList(intArray);

        System.out.println("Список строк: " + strList);
        System.out.println("Список чисел: " + intList);
    }
}