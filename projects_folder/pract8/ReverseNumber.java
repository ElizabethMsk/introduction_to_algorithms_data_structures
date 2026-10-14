package pract8;

public class ReverseNumber {
    public static void main(String[] args){
        int n=123456789;
        System.out.println((reverse(n,0)));
    }
    private static int reverse(int n,int acc){
        if (n==0){
            return acc;
        }
        return reverse(n/10,acc*10+(n%10));
    }


    }



