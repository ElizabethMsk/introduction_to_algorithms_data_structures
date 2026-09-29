package pract3;
import java.util.Arrays;
import java.util.Random;
public class RandomArray {
    public static void main(String[] args){
        int n=5;
        double[] arr1=new double[n];
        System.out.println("class Math");
        for(int i=0;i<n;i++){
            arr1[i]=Math.random()*100;
            System.out.print(arr1[i]+" ");
        }
        Arrays.sort(arr1);
        System.out.println("\nafter sorting");
        for (int i = 0; i < n; i++) {
            System.out.print(arr1[i] + " ");
        }
        System.out.println("\n\nclass Random");
        double[] arr2 = new double[n];
        Random rnd = new Random();
        for (int i = 0; i < n; i++) {
            arr2[i] = rnd.nextDouble() * 100;
            System.out.print(arr2[i] + " ");
        }
        Arrays.sort(arr2);
        System.out.println("\nafter sorting");
        for (int i = 0; i < n; i++) {
            System.out.print(arr2[i] + " ");
        }
    }
}
