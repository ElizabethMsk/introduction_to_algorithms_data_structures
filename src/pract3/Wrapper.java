package pract3;

public class Wrapper {
    public static void main(String[] args) {
        Double d1 = Double.valueOf(543423.142134);
        Double d2 = Double.valueOf("2132.74321");
        double num = Double.parseDouble("123.45");
        Double d3 = Double.valueOf(11323.43256);
        d3.intValue();
        d3.longValue();
        d3.floatValue();
        d3.doubleValue();
        System.out.println(d1);
        String s = Double.toString(3.14);
        System.out.printf("String %s",s);
    }
}
