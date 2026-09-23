package pract2;

public class TestBall {
    public static void main(String[] args){
        Ball ball=new Ball(10,20);
        System.out.println("Start "+ball);
        ball.setX(15);
        System.out.println(ball);
        ball.setXY(0,0);
        ball.move(10,20);
        System.out.println(ball);
        ball.move(-1,32);
        System.out.println(ball);
    }
}
