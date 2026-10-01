package pract7;

public class MovablePoint implements Movable{
    private  int x;
    private  int y;
    public MovablePoint(int x, int y){
        this.x=x;
        this.y=y;
    }
    public int getX() { return x; }
    public int getY() { return y; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }

    @Override
    public void moveUp() {
        y++;
    }

    @Override
    public void moveDown() {
        y--;
    }

    @Override
    public void moveLeft() {
        x--;
    }

    @Override
    public void moveRight() {
        x++;
    }

    @Override
    public void moveXY(int x, int y) {
        this.x=x;
        this.y=y;
    }
    public String toString(){
        return "x="+x+" y="+y;
    }
}
