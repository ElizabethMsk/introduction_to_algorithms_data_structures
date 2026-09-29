package pract4;
import java.util.Scanner;

public class Shop {
    enum Cat { E("Электроника"), C("Одежда"), F("Еда"), B("Книги");
        String n; Cat(String n) { this.n = n; }
    }
    enum Status { WAIT, PAID }
    static class P {
        String n; double p; Cat c;
        P(String n, double p, Cat c) { this.n = n; this.p = p; this.c = c; }
        public String toString() { return n + " - " + p + "р " + c.n ; }
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Логин: "); String l = s.nextLine();
        System.out.print("Пароль: "); String p = s.nextLine();
        if (!l.equals("admin") || !p.equals("1234")) {
            System.out.println("Ошибка входа"); return;
        }
        P[] shop = {
                new P("Телефон", 25000, Cat.E), new P("Ноутбук", 65000, Cat.E),
                new P("Футболка", 1500, Cat.C), new P("Хлеб", 50, Cat.F),
                new P("Java книга", 1200, Cat.B)
        };
        P[] cart = new P[10];
        int cc = 0;
        boolean run = true;
        while (run) {
            System.out.println("\n1-Каталоги  2-Категория  3-Все товары  4-В корзину  5-Корзина  6-Купить  0-Выход");
            String ch = s.nextLine();

            switch (ch) {
                case "1":
                    for (Cat c : Cat.values()) System.out.println(c.n);
                    break;
                case "2":
                    System.out.print("Номер категории (0-3): ");
                    int ci = Integer.parseInt(s.nextLine());
                    for (P x : shop) if (x.c == Cat.values()[ci]) System.out.println(x);
                    break;

                case "3":
                    for (int i = 0; i < shop.length; i++) System.out.println((i+1) + ". " + shop[i]);
                    break;

                case "4":
                    System.out.print("Номер товара: ");
                    int ni = Integer.parseInt(s.nextLine()) - 1;
                    if (ni >= 0 && ni < shop.length) cart[cc++] = shop[ni];
                    break;

                case "5":
                    double sum = 0;
                    for (int i = 0; i < cc; i++) { System.out.println(cart[i]); sum += cart[i].p; }
                    System.out.println("Итого: " + sum );
                    break;

                case "6":
                    if (cc == 0) System.out.println("Корзина пуста!");
                    else { System.out.println("Заказ " + Status.PAID ); cc = 0; }
                    break;

                case "0":
                    run = false; break;
            }
        }
    }
}