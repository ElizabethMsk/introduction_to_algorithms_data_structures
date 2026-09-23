package pract2;

import java.util.Scanner;

public class CircleTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Circle1 c1 = new Circle1(0, 0, 5.0, "red");
        Circle1 c2 = new Circle1(3, 4, 3.0, "blue");

        System.out.println("c1: " + c1);
        System.out.println("area c1: " + c1.getArea());
        System.out.println("length c1: " + c1.getLength());

        System.out.println("\nc2: " + c2);
        System.out.println("area c2: " + c2.getArea());
        System.out.println("length c2: " + c2.getLength());
        int result = c1.compareTo(c2);
        if (result == 1) {
            System.out.println("\nc1 > c2");
        } else if (result == -1) {
            System.out.println("\nc1 < c2");
        } else {
            System.out.println("\nc1 = c2");
        }

        System.out.print("\nnew radius c1: ");
        double newR = scanner.nextDouble();
        c1.setR(newR);
        System.out.println("c1 after changes: " + c1);
        System.out.println("new area c1: " + c1.getArea());
    }
}