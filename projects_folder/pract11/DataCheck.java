package pract11;
import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class DataCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Date now = new Date();
        SimpleDateFormat fmt = new SimpleDateFormat("dd.MM.yyyy");
        System.out.println("Current date: " + fmt.format(now));
        System.out.print("Enter date (dd.MM.yyyy): ");
        try {
            Date input = fmt.parse(sc.nextLine());
            int cmp = input.compareTo(now);

            if (cmp < 0) System.out.println("last date");
            else if (cmp > 0) System.out.println("future date");
            else System.out.println("current date");
            long diffDays = (input.getTime() - now.getTime()) / (1000 * 60 * 60 * 24);
            System.out.println("Difference: " + diffDays + " d");
        } catch (ParseException e) {
            System.out.println("error");
        }
    }
}