package pract2;

public class Shop {
    private Computers[] computers;
    private int count;
    public Shop(int capacity){
        computers=new Computers[capacity];
        count=0;
    }
    public void addComputer(Computers c){
        if (count<computers.length){
            computers[count]=c;
            count++;
        }
    }
    public boolean removeComputer(String model){
        for(int i=0; i< count; i++){
            if (computers[i].getModel().equals(model)){
                for (int j=i; j<count-1; j++){
                    computers[j]=computers[j+1];
                }
                count--;
                return true;
            }
        }
        return false;
    }
    public Computers findComputer(String model) {
        for (int i = 0; i < count; i++) {
            if (computers[i].getModel().equals(model)) {
                return computers[i];
            }
        }
        return null;
    }
    public void printAll() {
        for (int i = 0; i < count; i++) {
            System.out.println(computers[i]);
        }
    }
}
