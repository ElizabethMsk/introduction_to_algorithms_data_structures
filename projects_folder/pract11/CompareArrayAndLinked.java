package pract11;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CompareArrayAndLinked {

    public static void main(String[] args) {
        int size = 50000;
        int smallSize = 10000;
        System.out.println("add" + size + " elemtnts");
        List<Integer> arr1 = new ArrayList<>();
        long start1 = System.nanoTime();
        for (int i = 0; i < size; i++) arr1.add(i);
        System.out.println("   ArrayList:  " + (System.nanoTime() - start1) / 1_000_000 );

        List<Integer> link1 = new LinkedList<>();
        long start2 = System.nanoTime();
        for (int i = 0; i < size; i++) link1.add(i);
        System.out.println("   LinkedList: " + (System.nanoTime() - start2) / 1_000_000 + " \n");

        List<Integer> arrPrep = new ArrayList<>();
        List<Integer> linkPrep = new LinkedList<>();
        for (int i = 0; i < smallSize; i++) {
            arrPrep.add(i);
            linkPrep.add(i);
        }
        System.out.println("add in the beginning" + smallSize + "elements:");
        long start3 = System.nanoTime();
        for (int i = 0; i < smallSize; i++) arrPrep.add(0, i);
        System.out.println("   ArrayList:  " + (System.nanoTime() - start3) / 1_000_000 );
        long start4 = System.nanoTime();
        for (int i = 0; i < smallSize; i++) linkPrep.add(0, i);
        System.out.println("   LinkedList: " + (System.nanoTime() - start4) / 1_000_000 + " \n");
        System.out.println(" get element(100000 times at the middle):");
        int middle = size / 2;
        List<Integer> arrGet = new ArrayList<>();
        List<Integer> linkGet = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            arrGet.add(i);
            linkGet.add(i);
        }

        long start5 = System.nanoTime();
        for (int i = 0; i < 100000; i++) arrGet.get(middle);
        System.out.println("   ArrayList:  " + (System.nanoTime() - start5) / 1_000_000 );
        long start6 = System.nanoTime();
        for (int i = 0; i < 100000; i++) linkGet.get(middle);
        System.out.println("   LinkedList: " + (System.nanoTime() - start6) / 1_000_000 +"\n");
        System.out.println("searching element(1000 times):");
        int target = size - 1;
        long start7 = System.nanoTime();
        for (int i = 0; i < 1000; i++) arrGet.contains(target);
        System.out.println("   ArrayList:  " + (System.nanoTime() - start7) / 1_000_000 );

        long start8 = System.nanoTime();
        for (int i = 0; i < 1000; i++) linkGet.contains(target);
        System.out.println("   LinkedList: " + (System.nanoTime() - start8) / 1_000_000 +"\n");

    }
}