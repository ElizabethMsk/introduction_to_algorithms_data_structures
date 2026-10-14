package pract13;

public class StringOperation {
    public static void main(String[] args) {
        String input = "I like Python!!!";
        processString(input);
    }
    public static void processString(String str) {
        System.out.println("Before: \"" + str + "\"");

        char lastChar = str.charAt(str.length() - 1);
        System.out.println("last symbol: '" + lastChar + "'");

        boolean endsWithExclamation = str.endsWith("!!!");
        System.out.println("Ends with \"!!!\": " + endsWithExclamation);

        boolean startsWithILike = str.startsWith("I like");
        System.out.println("Begins with\"I like\": " + startsWithILike);

        boolean containsJava = str.contains("Java");
        System.out.println("Contains \"Java\": " + containsJava);
        int javaIndex = str.indexOf("Java");
        System.out.println("Java index \"Java\": " + javaIndex);

        String replacedString = str.replace('a', 'o');
        System.out.println("replace 'a' - 'o': \"" + replacedString + "\"");

        String upperString = str.toUpperCase();
        System.out.println("Upper case: \"" + upperString + "\"");

        String lowerString = str.toLowerCase();
        System.out.println("Lower case: \"" + lowerString + "\"");
        if (javaIndex != -1) {
            String extractedJava = str.substring(javaIndex, javaIndex + 4);
            System.out.println("Extracted: \"" + extractedJava + "\"");
        } else {
            System.out.println("Java wasn't found");
        }
        }
}

