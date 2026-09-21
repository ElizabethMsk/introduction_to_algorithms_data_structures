package pract1;

import java.util.Scanner;

public class Main5 {
    public static long factorial(int n){
        long res=1;
        for (int i=1; i<=n;i++){
            res*=i;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter n"+'\n');
        int n=1;
        n=scanner.nextInt();
        System.out.println("factorial "+factorial(n));

    }
}
