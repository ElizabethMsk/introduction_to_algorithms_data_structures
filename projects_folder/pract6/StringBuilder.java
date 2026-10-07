package pract6;
import java.util.Stack;

interface Command {
    void execute();
    void undo();
}
class AppendCommand implements Command {
    private final java.lang.StringBuilder target;
    private final String text;
    private int prevLength;

    AppendCommand(java.lang.StringBuilder target, String text) {
        this.target = target;
        this.text = text;
    }
    @Override
    public void execute() {
        prevLength = target.length();
        target.append(text);
    }

    @Override
    public void undo() {
        target.delete(prevLength, target.length());
    }
}
class DeleteCommand implements Command {
    private final java.lang.StringBuilder target;
    private final int start, end;
    private String deletedText;

    DeleteCommand(java.lang.StringBuilder target, int start, int end) {
        this.target = target;
        this.start = start;
        this.end = end;
    }

    @Override
    public void execute() {
        deletedText = target.substring(start, end);
        target.delete(start, end);
    }

    @Override
    public void undo() {
        target.insert(start, deletedText);
    }
}
public class StringBuilder {
    private final java.lang.StringBuilder target = new java.lang.StringBuilder();
    private final Stack<Command> history = new Stack<>();

    public StringBuilder append(String text) {
        Command cmd = new AppendCommand(target, text);
        cmd.execute();
        history.push(cmd);
        return this;
    }
    public StringBuilder delete(int start, int end) {
        Command cmd = new DeleteCommand(target, start, end);
        cmd.execute();
        history.push(cmd);
        return this;
    }
    public void undo() {
        if (!history.isEmpty()) {
            history.pop().undo();
        } else {
            System.out.println("История пуста!");
        }
    }
    @Override
    public String toString() {
        return target.toString();
    }

    public static void main(String[] args) {
        StringBuilder usb = new StringBuilder();

        usb.append("Привет").append(", мир!");
        System.out.println("После добавления: " + usb);
        usb.delete(7, 12);
        System.out.println("После удаления: " + usb);
        usb.undo();
        System.out.println("После 1-го undo: " + usb);
        usb.undo();
        System.out.println("После 2-го undo: " + usb);
        usb.undo();
        System.out.println("После 3-го undo: " + usb);
    }
}