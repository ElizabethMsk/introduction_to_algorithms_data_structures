package pract7;

public class MathF implements MathCalculable{
    @Override
    public double power(double base, double exponent) {
        return Math.pow(base,exponent);
    }

    @Override
    public double modulus(double real, double imaginary) {
        return Math.sqrt((real*real+imaginary+imaginary));
    }
    public double getCircumference(double radius){
        return 2*PI*radius;
    }
}
