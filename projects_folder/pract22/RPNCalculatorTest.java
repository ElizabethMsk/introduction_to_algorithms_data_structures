package pract22;

public class RPNCalculatorTest {
    static int passed = 0, failed = 0;
    public static void main(String[] args) {
        test("2 3 +", 5.0, "Сложение");
        test("2 3 * 4 5 * +", 26.0, "Умножение и сложение");
        test("10 2 /", 5.0, "Деление");
        test("10 3 -", 7.0, "Вычитание");
        testException("10 0 /", "Деление на ноль");
        testException("1 +", "Недостаточно операндов");
        System.out.println("\nПройдено: " + passed + ", Провалено: " + failed);
    }
    static void test(String expr, double expected, String desc) {
        try {
            double result = RPNCalculator.calculate(expr);
            if (Math.abs(result - expected) < 0.0001) { System.out.println("✓ " + desc); passed++; }
            else { System.out.println("✗ " + desc); failed++; }
        } catch (Exception e) { System.out.println("✗ " + desc + ": " + e.getMessage()); failed++; }
    }
    static void testException(String expr, String expectedError) {
        try {
            RPNCalculator.calculate(expr);
            System.out.println("✗ " + expectedError + ": исключение не выброшено"); failed++;
        } catch (Exception e) { System.out.println("✓ " + expectedError); passed++; }
    }
}