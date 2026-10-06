package pract7;

public class MovableTest {
    public  static void main(String[] args){
        MovablePoint point =new MovablePoint(12,122);
        System.out.println("point "+point);
        point.moveUp();
        point.moveRight();
        System.out.println("after moveUp() и moveRight(): " + point);
        point.moveXY(67,-76);
        System.out.println("after point.moveXY(67,-76): " + point);
        MovableRectangle rect = new MovableRectangle(0, 10, 5, 5);
        System.out.println("rectangle: " + rect);
        rect.moveUp();
        System.out.println("after moveUp(): " + rect);

        rect.moveRight();
        System.out.println("after moveRight(): " + rect);

        rect.moveXY(2, -3);
        System.out.println("after moveXY(2, -3): " + rect);
    }
}
