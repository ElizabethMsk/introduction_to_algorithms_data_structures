package pract14;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class CorrectDate {

    private static final String DATE_REGEX =
            "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/(19[0-9]{2}|[2-9][0-9]{3})$";

    private static final Pattern pattern = Pattern.compile(DATE_REGEX);
    public static boolean isValidDateFormat(String date) {
        if (date == null) {
            return false;}
        Matcher matcher = pattern.matcher(date);
        return matcher.matches();}
    public static boolean isValidDate(String date) {
        if (!isValidDateFormat(date)) {
            return false;
        }
        String[] parts = date.split("/");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);
        int maxDays;
        switch (month) {
            case 2:
                maxDays = isLeapYear(year) ? 29 : 28;
                break;
            case 4: case 6: case 9: case 11:
                maxDays = 30;
                break;
            default:
                maxDays = 31;}
        return day >= 1 && day <= maxDays;}
    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);}
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] testDates = {
                "29/02/2000",
                "30/04/2003",
                "01/01/2003",
                "29/02/2001",
                "30-04-2003",
                "1/1/1899",
                "31/04/2003",
                "29/02/2004",
                "29/02/2100",
                "29/02/2000"
        };
        for (String date : testDates) {
            boolean valid = isValidDate(date);
            System.out.println("Date: \"" + date + "\"");
            System.out.println("Result: " + (valid ? "Correct" : "Incorrect"));
            System.out.println();
        }
        scanner.close();
    }
}