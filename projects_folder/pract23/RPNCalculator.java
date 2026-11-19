package pract23;

import java.util.Scanner;
import java.util.Stack;

public class RPNCalculator {

    public static double calculate(String expression) {
        Stack<Double> stack = new Stack<>();
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            switch (token) {
                case "+":
                    checkSize(stack);
                    stack.push(stack.pop() + stack.pop());
                    break;
                case "-":
                    checkSize(stack);
                    double b = stack.pop();
                    double a = stack.pop();
                    stack.push(a - b);
                    break;
                case "*":
                    checkSize(stack);
                    stack.push(stack.pop() * stack.pop());
                    break;
                case "/":
                    checkSize(stack);
                    double divisor = stack.pop();
                    if (divisor == 0) throw new ArithmeticException("Деление на ноль");
                    stack.push(stack.pop() / divisor);
                    break;
                default:
                    stack.push(Double.parseDouble(token));
            }
        }

        if (stack.size() != 1) throw new IllegalArgumentException("Некорректное выражение");
        return stack.pop();
    }
    private static void checkSize(Stack<Double> stack) {
        if (stack.size() < 2)
            throw new IllegalStateException("Невозможно выполнить операцию: недостаточно операндов");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите выражение в RPN (например: 2 3 +):");
        String expr = sc.nextLine();
        try {
            System.out.println("Результат: " + calculate(expr));
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}