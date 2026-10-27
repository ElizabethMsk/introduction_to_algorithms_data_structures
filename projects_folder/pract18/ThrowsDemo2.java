package pract18;

import java.util.Scanner;

public class ThrowsDemo2 {
    public void getKey() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter key: ");
        String key = myScanner.next();
        printDetails(key);
    }
    public void printDetails(String key) {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
    }
    private String getDetails(String key) {
        if (key.equals("")) {
            throw new RuntimeException("Key set to empty string");
        }
        return "data for " + key;
    }
    public static void main(String[] args) {
        ThrowsDemo2 demo = new ThrowsDemo2();
        demo.getKey();
    }
}