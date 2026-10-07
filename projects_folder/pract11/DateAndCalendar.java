package pract11;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class DateAndCalendar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter data:");
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Month(1-12): ");
        int month = scanner.nextInt();
        System.out.print("Day (1-31): ");
        int day = scanner.nextInt();
        System.out.print("Hours (0-23): ");
        int hour = scanner.nextInt();
        System.out.print("Minutes (0-59): ");
        int minute = scanner.nextInt();
        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month - 1, day, hour, minute);
        Date date = calendar.getTime();
        System.out.println("Объект Calendar: " + calendar.getTime());
        System.out.println("Объект Date:     " + date);
    }
}