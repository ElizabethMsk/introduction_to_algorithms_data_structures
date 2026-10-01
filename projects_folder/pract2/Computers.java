package pract2;

public class Computers {
    private String model;
    private double price;
    public Computers(String model, double price){
        this.model=model;
        this.price=price;
    }
    public String getModel(){
        return model;
    }
    public String toString(){
        return "model "+model+"price "+price;
    }
}
