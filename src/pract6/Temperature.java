package pract6;

interface Convertable{
    double convert(double celsius);
}
class Kelvin implements Convertable{

    @Override
    public double convert(double celsius) {
        return celsius+273;
    }
}
class Farenheit implements Convertable{

    @Override
    public double convert(double celsius) {
        return (celsius*1.8)+32;
    }
}
public class Temperature {
    public static void main(String[]args){
        double celsius=25;
        Convertable toKelvin=new Kelvin();
        Convertable toFarenheit=new Farenheit();
        double kelvin=toKelvin.convert(celsius);
        double farenheit=toFarenheit.convert(celsius);
        System.out.println("temperature C "+ celsius);
        System.out.println("temperature F "+ farenheit);
        System.out.println("temperature K "+ kelvin);
    }
}
