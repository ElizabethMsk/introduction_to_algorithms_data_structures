package pract8;

public class Withouttwozeros {
    public static void main(String[] args) {
        int a = 2; // 0
        int b = 3; // 1
        System.out.println(count(a, b));
    }

    public static int count(int a, int b) {
        if (a > b + 1) {
            return 0;
        }
        return comb(b + 1, a);
    }

    private static int comb(int n, int k) {
        if (k == 0 || k == n) {
            return 1;
        }
        return comb(n - 1, k - 1) + comb(n - 1, k);//правило паскаля    }
    }
}