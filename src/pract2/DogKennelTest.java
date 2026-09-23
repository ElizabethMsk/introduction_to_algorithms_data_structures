package pract2;
import java.util.Scanner;

public class DogKennelTest {
    public static void main(String[] args) {
        DogKennel kennel = new DogKennel(10);
        Scanner scanner = new Scanner(System.in);
        boolean i;

        do {
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();

            kennel.addDog(new Dog(name, age));

            System.out.print("Continue? ");
            String answ = scanner.nextLine();
            i = answ.equals("yes");
        } while (i);

        System.out.print("Search name: ");
        String searchName = scanner.nextLine();
        Dog found = kennel.findDog(searchName);
        System.out.println(found != null ? "Found: " + found : "Not found");

        System.out.print("Remove name: ");
        String removeName = scanner.nextLine();
        System.out.println(kennel.removeDog(removeName) ? "Removed" : "Not found");

        kennel.printAll();
    }
}