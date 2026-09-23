package pract2;

public class DogKennel {
    private Dog[] dogs;
    private int count;
    public DogKennel(int capacity){
        dogs=new Dog[capacity];
        count=0;
    }
    public void addDog(Dog dog){
        if(count< dogs.length){
            dogs[count]=dog;
            count++;
        }else{
            System.out.println("kennel full");
        }
    }
    public boolean removeDog(String name) {
        for (int i = 0; i < count; i++) {
            if (dogs[i].getName().equals((name))) {
                for (int j = i; j < count - 1; j++) {
                    dogs[j] = dogs[j + 1];
                }
                count--;
                return true;
            }
        }
    return false;
    }
    public Dog findDog(String name) {
        for (int i = 0; i < count; i++) {
            if (dogs[i].getName().equals(name)) {
                return dogs[i];
            }
        }
        return null;
    }
    public void printAll() {
        if (count == 0) {
            System.out.println("Питомник пуст.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(dogs[i]);
        }
    }
    public int getCount() {
        return count;
    }
}
