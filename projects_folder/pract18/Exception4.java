package pract18;

import java.util.Scanner;

public class Exception4 {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String intString = myScanner.next();

        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format!");
        } catch (ArithmeticException e) {
            System.out.println("Division by zero!");
        } catch (Exception e) {
            System.out.println("Unknown error: " + e.getMessage());
        } finally {
            System.out.println("Program finished!");
            myScanner.close();
        }
    }

    public static void main(String[] args) {
        Exception4 ex = new Exception4();
        ex.exceptionDemo();
    }
}