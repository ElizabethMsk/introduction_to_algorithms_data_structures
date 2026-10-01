package pract1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n=1;
        int y;
        int s=0;
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter n"+'\n');
        n=scanner.nextInt();
        int[] abc= new int[n];
        for (int i=0; i<n; i++){
            System.out.println("enter number"+'\n');
            y=scanner.nextInt();
            s+=y;
            abc[i]=y;
        }
        System.out.println("array ");
        for (int i=0; i<n; i++){
            System.out.print(abc[i]+"; ");
        }
        System.out.println();
        System.out.println("sum "+s);
        System.out.println("mean "+(s/n));
    }
}