package pract24;

import javax.swing.*;
import java.awt.event.*;

public class TextEditorGUI extends JFrame {
    private IDocument document;
    private ICreateDocument factory;
    private JTextArea textArea = new JTextArea(20, 50);

    public TextEditorGUI(ICreateDocument factory) {
        this.factory = factory;
        setTitle("Текстовый редактор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        fileMenu.add(createItem("New", e -> fileNew()));
        fileMenu.add(createItem("Open", e -> fileOpen()));
        fileMenu.add(createItem("Save", e -> fileSave()));
        fileMenu.add(createItem("Exit", e -> System.exit(0)));
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
        add(new JScrollPane(textArea));
        pack();
        setLocationRelativeTo(null);
    }

    private JMenuItem createItem(String text, ActionListener l) {
        JMenuItem item = new JMenuItem(text);
        item.addActionListener(l);
        return item;
    }

    private void fileNew() {
        document = factory.CreateNew();
        textArea.setText("");
        setTitle("Новый - " + document.getType());
    }

    private void fileOpen() {
        String path = JOptionPane.showInputDialog(this, "Путь к файлу:");
        if (path != null) {
            document = factory.CreateOpen(path);
            textArea.setText(document.getContent());
            setTitle(path + " - " + document.getType());
        }
    }

    private void fileSave() {
        if (document != null) {
            document.setContent(textArea.getText());
            document.save();
            JOptionPane.showMessageDialog(this, "Сохранено!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TextEditorGUI(new CreateTextDocument()).setVisible(true));
    }
}