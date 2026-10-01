package pract2;

public class Circle {
    private Point center;
    private double radius;
    private String color;

    public Circle(Point center, double radius, String color){
        this.center=center;
        this.radius=radius;
        this.color=color;
    }
    public Point getCenter(){
        return center;
    }
    public double getRadius(){
        return radius;
    }
    public double getArea(){
        return Math.PI*radius*radius;
    }
    public String toString(){
        return "center "+center+" radius "+radius;
    }
}
