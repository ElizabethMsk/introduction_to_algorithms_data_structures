package pract10;

public class StudentTest {
    public static void main(String[] args) {
        Student student1 = new Student("Harry", "Potter", "Magic", 2, "Hogwarts");
        System.out.println(student1);
        student1.setYear(3);
        student1.setGroup("Gryffindor");
        System.out.println("After changing: " + student1);
        System.out.println("Name: " + student1.getFirstName());
        System.out.println("year: " + student1.getYear());
    }

}
