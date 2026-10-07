package pract9;

public class Student {
    private int iDNumber;
    private double gpa;
    private String name;
    public Student(int iDNumber,double gpa, String name){
        this.iDNumber=iDNumber;
        this.gpa=gpa;
        this.name=name;
    }

    public int getiDNumber() {
        return iDNumber;
    }

    public double getGpa() {
        return gpa;
    }
    public String toString(){
        return name+"ID "+iDNumber+" GPA "+gpa;
    }
}
