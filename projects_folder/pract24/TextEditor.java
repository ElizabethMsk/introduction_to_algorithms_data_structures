package pract24;

interface IDocument {
    void save();
    String getType();
    String getContent();
    void setContent(String c);
}

class TextDocument implements IDocument {
    private String content = "";
    private String path = "";
    public void save() { System.out.println("Сохранён: " + path); }
    public String getType() { return "Текстовый документ"; }
    public String getContent() { return content; }
    public void setContent(String c) { this.content = c; }
    public void setPath(String p) { this.path = p; }
}

interface ICreateDocument {
    IDocument CreateNew();
    IDocument CreateOpen(String path);
}

class CreateTextDocument implements ICreateDocument {
    public IDocument CreateNew() {
        System.out.println("Создан новый текстовый документ");
        return new TextDocument();
    }
    public IDocument CreateOpen(String path) {
        System.out.println("Открыт текстовый документ: " + path);
        TextDocument doc = new TextDocument();
        doc.setPath(path);
        doc.setContent("Данные из файла " + path);
        return doc;
    }
}

class EditorApp {
    private IDocument document;
    private ICreateDocument factory;
    public EditorApp(ICreateDocument factory) { this.factory = factory; }
    public void fileNew() { document = factory.CreateNew(); }
    public void fileOpen(String path) { document = factory.CreateOpen(path); }
    public void fileSave() {
        if (document != null) document.save();
        else System.out.println("Нет документа для сохранения");
    }
    public void fileExit() { System.out.println("Выход из редактора"); }
    public void showInfo() {
        if (document != null) System.out.println("Текущий документ: " + document.getType());
    }
}

public class TextEditor {
    public static void main(String[] args) {
        EditorApp app = new EditorApp(new CreateTextDocument());
        app.fileNew();
        app.showInfo();
        app.fileSave();
        app.fileOpen("test.txt");
        app.fileSave();
        app.fileExit();
    }
}