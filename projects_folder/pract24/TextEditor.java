package pract24;

interface IDocument {
    void save(); String getType(); String getContent(); void setContent(String c);
}

class TextDocument implements IDocument {
    private String content = "", path = "";
    public void save() { System.out.println("Сохранён: " + path); }
    public String getType() { return "Текстовый документ"; }
    public String getContent() { return content; }
    public void setContent(String c) { this.content = c; }
    public void setPath(String p) { this.path = p; }
}

interface ICreateDocument {
    IDocument CreateNew(); IDocument CreateOpen(String path);
}

class CreateTextDocument implements ICreateDocument {
    public IDocument CreateNew() { return new TextDocument(); }
    public IDocument CreateOpen(String path) {
        TextDocument doc = new TextDocument(); doc.setPath(path);
        doc.setContent("Данные из " + path); return doc;
    }
}

class EditorApp {
    private IDocument document; private ICreateDocument factory;
    public EditorApp(ICreateDocument f) { this.factory = f; }
    public void fileNew() { document = factory.CreateNew(); }
    public void fileOpen(String path) { document = factory.CreateOpen(path); }
    public void fileSave() { if (document != null) document.save(); else System.out.println("Нет документа"); }
    public void showInfo() { if (document != null) System.out.println("Текущий: " + document.getType()); }
}

public class TextEditor {
    public static void main(String[] args) {
        EditorApp app = new EditorApp(new CreateTextDocument());
        app.fileNew(); app.showInfo(); app.fileSave();
        app.fileOpen("test.txt"); app.fileSave();
    }
}