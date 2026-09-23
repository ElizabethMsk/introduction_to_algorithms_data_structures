package pract2;

public class Circle1 {
    private double x;
    private double y;
    private double r;
    private String colour;
    public Circle1 (double x, double y, double r, String colour){
        this.x=x;
        this.y=y;
        this.r=r;
        this.colour=colour;
    }
   public  double getX(){
        return x;
    }
    public void  setX(double x){
        this.x=x;
    }
    public double getY() {
        return y;
    }
    public void setY(double y) {
        this.y = y;
    }
    public double getR() {
        return r;
    }
    public void setR(double r) {
        this.r = r;
    }
    public String getColour() {
        return colour;
    }
    public void setColour(String colour) {
        this.colour = colour;
    }
    public double getArea() {
        return Math.PI * r * r;
    }
    public double getLength() {
        return 2 * Math.PI * r;
    }
    public int compareTo(Circle1 other) {
        if (this.r > other.r) return 1;
        if (this.r < other.r) return -1;
        return 0;
    }
    public String toString() {
        return "Circle[x=" + x + ", y=" + y + ", r=" + r + ", colour=" + colour + "]";
    }

}
