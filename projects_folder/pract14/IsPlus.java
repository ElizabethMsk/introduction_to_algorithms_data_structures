package pract14;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class IsPlus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter: ");
        String text = scanner.nextLine();
        Pattern pattern = Pattern.compile("\\d(?![+])");
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            System.out.println("numbers without +");
        } else {
            System.out.println("correct");
        }

        scanner.close();
    }
}