package pract2;
import java.util.Scanner;

public class ShopTest {
    public static void main(String[] args) {
        Shop shop = new Shop(10);
        Scanner scanner = new Scanner(System.in);
        boolean i;

        do {
            System.out.print("Model: ");
            String model = scanner.nextLine();
            System.out.print("Price: ");
            double price = scanner.nextDouble();
            scanner.nextLine();

            shop.addComputer(new Computers(model, price));

            System.out.print("Continue? ");
            String answ = scanner.nextLine();
            i = answ.equals("yes");
        } while (i);

        System.out.print("Search model: ");
        String searchModel = scanner.nextLine();
        Computers found = shop.findComputer(searchModel);
        System.out.println(found != null ? "Found: " + found : "Not found");

        System.out.print("Remove model: ");
        String removeModel = scanner.nextLine();
        System.out.println(shop.removeComputer(removeModel) ? "Removed" : "Not found");

        shop.printAll();
    }
}