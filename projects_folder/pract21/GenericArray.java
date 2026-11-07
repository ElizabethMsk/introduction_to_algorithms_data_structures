package pract21;

public class GenericArray<T> {
    private Object[] elements;
    public GenericArray(int size) {
        elements = new Object[size];
    }
    public void set(int index, T value) {
        elements[index] = value;
    }
    @SuppressWarnings("unchecked")
    public T get(int index) {
        return (T) elements[index];
    }

    public static void main(String[] args) {
        GenericArray<String> stringArray = new GenericArray<>(3);
        stringArray.set(0, "Hello");
        stringArray.set(1, "World");

        System.out.println("Элемент 0: " + stringArray.get(0));
        System.out.println("Элемент 1: " + stringArray.get(1));

        GenericArray<Double> doubleArray = new GenericArray<>(2);
        doubleArray.set(0, 3.14);
        System.out.println("Элемент 0 (Double): " + doubleArray.get(0));
    }
}