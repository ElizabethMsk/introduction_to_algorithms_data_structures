package pract20;

class MinMax<T extends Comparable<T>> {
    private T[] arr;
    public MinMax(T[] arr) {
        this.arr = arr;
    }

    public T getMin() {
        T min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(min) < 0) {
                min = arr[i];
            }
        }
        return min;
    }

    public T getMax() {
        T max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(max) > 0) {
                max = arr[i];
            }
        }
        return max;
    }
}
class Calculator {
    public static double sum(Number a, Number b) {
        return a.doubleValue() + b.doubleValue();
    }

    public static double multiply(Number a, Number b) {
        return a.doubleValue() * b.doubleValue();
    }

    public static double divide(Number a, Number b) {
        if (b.doubleValue() == 0) {
            throw new ArithmeticException("Деление на ноль!");
        }
        return a.doubleValue() / b.doubleValue();
    }

    public static double subtraction(Number a, Number b) {
        return a.doubleValue() - b.doubleValue();
    }
}

public class MinMaxCalculatorTest {
    public static void main(String[] args) {
        Integer[] nums = {5, 2, 8, 1, 9, 3};
        MinMax<Integer> mm = new MinMax<>(nums);
        System.out.println("Массив: 5, 2, 8, 1, 9, 3");
        System.out.println("Мин: " + mm.getMin());
        System.out.println("Макс: " + mm.getMax());
        System.out.println("\nCalculator:");
        System.out.println("sum(10, 5.5) = " + Calculator.sum(10, 5.5));
        System.out.println("multiply(3, 4.0) = " + Calculator.multiply(3, 4.0));
        System.out.println("divide(10, 2) = " + Calculator.divide(10, 2));
        System.out.println("subtraction(10.5, 3) = " + Calculator.subtraction(10.5, 3));
    }
}