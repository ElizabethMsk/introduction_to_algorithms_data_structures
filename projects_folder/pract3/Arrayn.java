package pract3;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;
public class Arrayn {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter n"+'\n');
        boolean isGood=false;
        int n=0;
        while(!isGood){
            try{
                n=scanner.nextInt();
                isGood=true;
            }catch (InputMismatchException e){
                System.out.println("not number? try again!");
                scanner.next();
            }
        }
        Random random=new Random();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++){
            arr[i]=random.nextInt(n);
        }
        int a=0;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
            if (arr[i]%2==0){
                a+=1;
            }

        }
        System.out.print(" \n");
        int[] arr2=new int[n];
        int b=0;
        for (int i = 0; i < n; i++) {

            if (arr[i]%2==0){
                arr2[b]=arr[i];
                System.out.print(arr2[b] + " ");
                b+=1;
            }

        }



    }

}
