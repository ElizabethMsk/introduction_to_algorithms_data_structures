package pract21;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Task4 {
    public static void printFirst5Files(String directoryPath) {
        File dir = new File(directoryPath);
        File[] files = dir.listFiles();

        if (files != null) {
            List<File> fileList = new ArrayList<>();
            for (File f : files) {
                fileList.add(f);
            }

            System.out.println("Первые 5 элементов каталога '" + directoryPath + "':");
            int limit = Math.min(5, fileList.size());
            for (int i = 0; i < limit; i++) {
                System.out.println((i + 1) + ". " + fileList.get(i).getName());
            }
        } else {
            System.out.println("Каталог не найден или пуст.");
        }
    }
    public static void main(String[] args) {
        printFirst5Files(".");
    }
}