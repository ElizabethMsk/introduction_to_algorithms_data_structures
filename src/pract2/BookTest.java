package pract2;

public class BookTest {
    public static void main(String[] args) {
        BookShelf shelf = new BookShelf(5);
        shelf.addBook(new Book("Pushkin", "Eugene Onegin", 1833));
        shelf.addBook(new Book("Dostoevsky", "Crime and punishment", 1866));
        shelf.addBook(new Book("Tolstoy", "War and peace", 1869));
        shelf.addBook(new Book("Chekhov", "The Cherry Orchard", 1904));
        shelf.addBook(new Book("Bulgakov", "The Master and Margarita", 1967));
        shelf.printAll();
        System.out.println("\n the oldest book");
        System.out.println(shelf.getOldest());
        System.out.println("\n the newest book");
        System.out.println(shelf.getNewest());
        System.out.println("\n sorted by year");
        shelf.sortByYear();
        shelf.printAll();
    }
}