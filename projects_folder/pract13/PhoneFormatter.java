package pract13;

public class PhoneFormatter {
    public static String formatPhone(String phone) {
        String cleaned = phone.replaceAll("[\\s\\-\\(\\)]", "");
        String countryCode;
        String number;
        if (cleaned.startsWith("+")) {
            countryCode = cleaned.substring(1, cleaned.length() - 10);
            number = cleaned.substring(cleaned.length() - 10);
        } else if (cleaned.startsWith("8") && cleaned.length() == 11) {
            countryCode = "7";
            number = cleaned.substring(1);
        } else {
            return "Error";}
        String part1 = number.substring(0, 3);
        String part2 = number.substring(3, 6);
        String part3 = number.substring(6, 10);
        StringBuilder result = new StringBuilder();
        result.append("+").append(countryCode).append(" ")
                .append(part1).append("-")
                .append(part2).append("-")
                .append(part3);

        return result.toString();}

    public static void main(String[] args) {
        String[] phones = {
                "+79175655655",
                "+104289652211",
                "89175655655",
                "+7 917-565-56-55",
                "+1 (234) 567-8901"};

        for (String phone : phones) {
            System.out.println("Before:  " + phone);
            System.out.println("Result: " + formatPhone(phone));
        }
    }
}