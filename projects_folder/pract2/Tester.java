package pract2;

public class Tester {
    public static void main(String[] args){
        Circle[] circles=new Circle[3];
        circles[0]=new Circle(new Point(0,-2),5.0,"green");
        circles[1]=new Circle(new Point(2,1),3.9,"pink");
        circles[2]=new Circle(new Point(9,0),9.5,"blue");

        for (Circle c: circles){
            System.out.println(c);
        }
    }
}
