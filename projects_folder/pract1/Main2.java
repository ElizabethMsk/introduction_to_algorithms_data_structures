package pract1;

import java.util.Scanner;
public class Main2 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter n");
        int min=999999;
        int max=-999999;
        int n =scanner.nextInt();
        int[] arr=new int[n];
        for (int i=0; i<n; i++){
            System.out.println("enter number");
            arr[i] = scanner.nextInt();
        }
        int k=1;
        while(k<n){
            if (arr[k]<min){
                min=arr[k];
            }
            if (arr[k]>max){
                max=arr[k];
            }
            k++;
        }
        int sum=0;
        int j = 0;
        do {
            sum+=arr[j];
            j++;
        } while (j < n);

        System.out.println("sum "+sum);
        System.out.println("max "+(max));
        System.out.println("min"+(min));
        }

}
