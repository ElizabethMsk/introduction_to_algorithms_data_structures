package pract22;

import java.util.Scanner;
import java.util.Stack;

public class RPNCalculator {
    public static double calculate(String expression) {
        Stack<Double> stack = new Stack<>();
        String[] tokens = expression.trim().split("\\s+");
        for (String token : tokens) {
            switch (token) {
                case "+": checkSize(stack); stack.push(stack.pop() + stack.pop()); break;
                case "-": checkSize(stack); double b = stack.pop(); stack.push(stack.pop() - b); break;
                case "*": checkSize(stack); stack.push(stack.pop() * stack.pop()); break;
                case "/": checkSize(stack); double d = stack.pop(); if (d == 0) throw new ArithmeticException("Деление на ноль"); stack.push(stack.pop() / d); break;
                default: stack.push(Double.parseDouble(token));
            }
        }
        if (stack.size() != 1) throw new IllegalArgumentException("Некорректное выражение");
        return stack.pop();
    }
    private static void checkSize(Stack<Double> stack) {
        if (stack.size() < 2) throw new IllegalStateException("Недостаточно операндов");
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