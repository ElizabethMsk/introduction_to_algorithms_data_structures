package pract13;

public class Shirt {
    private String code;
    private String description;
    private String color;
    private String size;

    public Shirt() {}
    public Shirt(String code, String description, String color, String size) {
        this.code = code;
        this.description = description;
        this.color = color;
        this.size = size;
    }
    public static Shirt fromString(String shirtStr) {
        String[] parts = shirtStr.split(",");
        if (parts.length >= 4) {
            return new Shirt(
                    parts[0].trim(),
                    parts[1].trim(),
                    parts[2].trim(),
                    parts[3].trim());
        }
        return null;
    }
    @Override
    public String toString() {
        return "Code: " + code +
                "\nDescription: " + description +
                "\nColor: " + color +
                "\nSize: " + size;
    }
    public String getCode() { return code; }
    public String getDescription() { return description; }
    public String getColor() { return color; }
    public String getSize() { return size; }
}