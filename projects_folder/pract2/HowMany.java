package pract2;

import java.util.Scanner;

public class HowMany {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter text");
        String text = scanner.nextLine();
        String[] words = text.trim().split(" ");
        System.out.println("number of words " + words.length);
        for (int i = 0; i < words.length; i++) {
            System.out.println((i + 1) + ": " + words[i]);
        }
    }
}