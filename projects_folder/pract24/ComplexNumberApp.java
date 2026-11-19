package pract24;

interface IComplexNumber {
    double getReal();
    double getImaginary();
    IComplexNumber add(IComplexNumber o);
    IComplexNumber subtract(IComplexNumber o);
    IComplexNumber multiply(IComplexNumber o);
}

class ComplexNumber implements IComplexNumber {
    private double real, imaginary;

    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public double getReal() { return real; }
    public double getImaginary() { return imaginary; }

    public IComplexNumber add(IComplexNumber o) {
        return new ComplexNumber(real + o.getReal(), imaginary + o.getImaginary());
    }

    public IComplexNumber subtract(IComplexNumber o) {
        return new ComplexNumber(real - o.getReal(), imaginary - o.getImaginary());
    }

    public IComplexNumber multiply(IComplexNumber o) {
        return new ComplexNumber(
                real * o.getReal() - imaginary * o.getImaginary(),
                real * o.getImaginary() + imaginary * o.getReal()
        );
    }

    public String toString() {
        return real + (imaginary >= 0 ? "+" : "") + imaginary + "i";
    }
}

interface IComplexNumberFactory {
    IComplexNumber create(double real, double imaginary);
}

class ComplexNumberFactory implements IComplexNumberFactory {
    public IComplexNumber create(double real, double imaginary) {
        return new ComplexNumber(real, imaginary);
    }
}

public class ComplexNumberApp {
    public static void main(String[] args) {
        IComplexNumberFactory factory = new ComplexNumberFactory();
        IComplexNumber c1 = factory.create(3, 4);
        IComplexNumber c2 = factory.create(1, 2);

        System.out.println("c1 = " + c1);
        System.out.println("c2 = " + c2);
        System.out.println("c1 + c2 = " + c1.add(c2));
        System.out.println("c1 - c2 = " + c1.subtract(c2));
        System.out.println("c1 * c2 = " + c1.multiply(c2));
    }
}