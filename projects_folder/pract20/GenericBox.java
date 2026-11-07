package pract20;

import java.io.Serializable;

class Animal {
    String name;
    Animal(String name) { this.name = name; }
    public String toString() { return "Animal: " + name; }
}
class Cat extends Animal implements Serializable {
    Cat(String name) { super(name); }
}
class GenericBoxes<T extends Comparable<T>, V extends Animal & Serializable, K extends Number> {
    private T valT;
    private V valV;
    private K valK;
    public GenericBoxes(T valT, V valV, K valK) {
        this.valT = valT;
        this.valV = valV;
        this.valK = valK;
    }
    public T getValT() { return valT; }
    public V getValV() { return valV; }
    public K getValK() { return valK; }
    public void printClassNames() {
        System.out.println("T -> " + valT.getClass().getSimpleName());
        System.out.println("V -> " + valV.getClass().getSimpleName());
        System.out.println("K -> " + valK.getClass().getSimpleName());
    }

    public String toString() {
        return valT + " | " + valV + " | " + valK;
    }
}

public class GenericBox {
    public static void main(String[] args) {
        // T = String (Comparable), V = Cat (Animal + Serializable), K = Integer (Number)
        GenericBoxes<String, Cat, Integer> box =
                new GenericBoxes<>("Hello", new Cat("Barsik"), 42);

        System.out.println(box);
        System.out.println();
        box.printClassNames();

        System.out.println("\nЗначения:");
        System.out.println("T = " + box.getValT());
        System.out.println("V = " + box.getValV());
        System.out.println("K = " + box.getValK());
    }
}