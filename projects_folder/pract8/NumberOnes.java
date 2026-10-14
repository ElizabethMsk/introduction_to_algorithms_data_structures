package pract8;
import java.util.Scanner;

public class NumberOnes{

    public static int numberOnes() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n == 0) {
            int next = sc.nextInt();
            if (next == 0) {
                return 0;
            }
            return (next == 1 ? 1 : 0) + numberOnes();
        }

        return (n == 1 ? 1 : 0)+numberOnes();
    }

    public static void main(String[] args) {
        System.out.println("Введите последовательность (завершите двумя нулями):");
        System.out.println("Количество единиц: "+numberOnes());
    }
}