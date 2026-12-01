package pract22;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Stack;

class CalcModel {
    public double calculate(String expression) {
        Stack<Double> stack = new Stack<>();
        for (String token : expression.trim().split("\\s+")) {
            switch (token) {
                case "+": check(stack); stack.push(stack.pop() + stack.pop()); break;
                case "-": check(stack); double b = stack.pop(); stack.push(stack.pop() - b); break;
                case "*": check(stack); stack.push(stack.pop() * stack.pop()); break;
                case "/":
                    check(stack);
                    double d = stack.pop();
                    if (d == 0) throw new ArithmeticException("Деление на ноль");
                    stack.push(stack.pop() / d);
                    break;
                default: stack.push(Double.parseDouble(token));
            }
        }
        if (stack.size() != 1) throw new IllegalArgumentException("Некорректное выражение");
        return stack.pop();
    }

    private void check(Stack<Double> s) {
        if (s.size() < 2) throw new IllegalStateException("Недостаточно операндов");
    }
}

class CalcView extends JFrame {
    private JTextField display = new JTextField(20);
    private JButton calcBtn = new JButton("Вычислить");
    private JButton clearBtn = new JButton("Очистить");

    public CalcView() {
        setTitle("RPN Калькулятор (MVC)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        display.setEditable(true);
        display.setText("");
        add(new JLabel("Выражение:"));
        add(display);
        add(calcBtn);
        add(clearBtn);
        pack();
        setLocationRelativeTo(null);
    }
    public String getExpr() { return display.getText(); }
    public void setResult(String r) { display.setText(r); }
    public void clear() { display.setText(""); }
    public void onCalc(ActionListener l) { calcBtn.addActionListener(l); }
    public void onClear(ActionListener l) { clearBtn.addActionListener(l); }
}
class CalcController {
    public CalcController(CalcModel m, CalcView v) {
        v.onCalc(e -> {
            try {
                v.setResult(String.valueOf(m.calculate(v.getExpr())));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(v, "Ошибка:" + ex.getMessage());
            }
        });
        v.onClear(e -> v.clear());
    }
}

public class RPNCalculatorGUI {
    public static void main(String[] args) {
        CalcView view = new CalcView();
        new CalcController(new CalcModel(), view);
        view.setVisible(true);
    }
}