package pract18;

public class ThrowsDemo {
    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }
    public void printMessage(String key) {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        System.out.println("Test 1:");
        demo.printMessage("test");
        System.out.println("\nTest 2:");
        demo.printMessage(null);
    }
}