package pract2;

import java.util.Random;
import java.util.Scanner;

public class Poker {
    public static  void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();
        String[] suits={"S","H","D","C"};
        String[] ranks={"2","3","4","5","6","7","8","9","10","J","Q","K","A"};
        String[] deck=new String[52];
        int index=0;
        for (String suit: suits){
            for (String rank:ranks){
                deck[index++]=rank+suit;
            }
        }
        for (int i=51; i>0;i--){
            int j=random.nextInt(i+1);
            String temp=deck[i];
            deck[j]=temp;
        }
        System.out.println("number of players");
        int n=scanner.nextInt();
        int cardIndex=0;
        for (int player=1;player<=n;player++){
            System.out.println("player "+player);
            for(int card=0;card<5;card++){
                System.out.println(deck[cardIndex]);
                cardIndex++;
            }
            System.out.println("\n");
        }
    }
}
