package pract13;

public class AddressTest {
    public static void main(String[] args) {
        String addr1 = "Russia, Moscow, Moscow, Red Square, 10, 2, 15";
        String addr4 = " France ,  Il de France ,  Paris ,  Champs-Elysees ,  42 ,  B ,  7 ";
        String addr2 = "Russia. Moscow. Moscow. Red Square. 10. 2. 15";
        String addr3 = " France ;  Il de France ;  Paris ;  Champs-Elysees ;  42 ;  B ;  7 ";

        Address a1 = Address.parseWithStringTokenizer(addr1);
        Address a4 = Address.parseWithStringTokenizer(addr4);
        Address a2 = Address.parseWithStringTokenizer(addr2);
        Address a3 = Address.parseWithStringTokenizer(addr3);
        System.out.println("Address 1: " + a1);
        System.out.println("Address 4: " + a4);
        System.out.println("Address 2: " + a2);
        System.out.println("Address 3: " + a3);

    }
}