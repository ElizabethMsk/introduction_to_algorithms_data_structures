package pract14;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Password{
    private static final String PASSWORD_REGEX = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)[A-Za-z\\d_]{8,}$";
    private static final Pattern pattern = Pattern.compile(PASSWORD_REGEX);
    public static boolean isPasswordValid(String password) {
        if (password == null) {
            return false;}
        Matcher matcher = pattern.matcher(password);
        return matcher.matches();}
    public static String validateWithDetails(String password) {
        if (password == null) {
            return "Error";}
        StringBuilder sb = new StringBuilder();
        boolean isValid = true;
        if (password.length() < 8) {
            sb.append("length less then 8: ").append(password.length()).append("\n");
            isValid = false;
        } else {
            sb.append("length: ").append(password.length()).append("\n");
        }
        if (!password.matches("[A-Za-z\\d_]+")) {
            sb.append("wrong symbols\n");
            isValid = false;
        } else {
            sb.append("normal symbols\n");
        }
        if (!password.matches(".*[A-Z].*")) {
            sb.append("no uppercase\n");
            isValid = false;
        } else {
            sb.append("uppercase\n");
        }

        if (!password.matches(".*[a-z].*")) {
            sb.append("no lowercase\n");
            isValid = false;
        } else {
            sb.append("lowercase\n");
        }
        if (!password.matches(".*\\d.*")) {
            sb.append("no numbers\n");
            isValid = false;
        } else {
            sb.append("is number\n");}
        sb.append(isValid ? "good" : "weak");
        return sb.toString();}
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] testPasswords = {
                "F032_Password",
                "TrySpy1",
                "smart_pass",
                "A007",
                "12345678",
                "ABCDEFGH",
        };
        for (String pwd : testPasswords) {
            System.out.println("pasword: \"" + pwd + "\"");
            System.out.println("result: " + (isPasswordValid(pwd) ? "good" : "weak"));
            System.out.println();
        }
    }
}