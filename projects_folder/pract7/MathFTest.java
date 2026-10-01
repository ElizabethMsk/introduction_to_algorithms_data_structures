package pract7;

public class MathFTest {
 public static void main(String[] args){
     MathF calc=new MathF();
     double base = 2.0;
     double exp = 3.0;
     double resultPower = calc.power(base, exp);
     System.out.printf("%.2f в степени %.2f = %.2f \n", base, exp, resultPower);
  double real = 3.0;
  double imag = 4.0;
  double resultModulus = calc.modulus(real, imag);
  System.out.printf("Модуль числа %.2f + %f.2i = %.2f\n", real, imag, resultModulus);
  double radius = 5.0;
  double circumference = calc.getCircumference(radius);
  System.out.printf("Длина окружности с радиусом %.2f = %.2f", radius, circumference);
 }
}
