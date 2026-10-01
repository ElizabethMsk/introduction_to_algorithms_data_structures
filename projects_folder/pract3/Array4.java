package pract3;

import java.util.Arrays;
import java.util.Random;

public class Array4 {
    public static void main(String[] args){
        int n=4;
        boolean v=true;
        Random random=new Random();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++){
            arr[i]=random.nextInt(89)+10;
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");

        }
        for (int i = 1; i < n; i++) {
            if (arr[i]<=arr[i-1]){
                v=false;
            }

        }
        if (v){
            System.out.print("является возрастающей последовательностью.");
        }
        else {
            System.out.print("не является возрастающей последовательностью.");
        }

    }
}
