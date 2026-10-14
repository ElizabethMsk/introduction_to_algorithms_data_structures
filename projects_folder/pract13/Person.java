package pract13;

public class Person {
    private String lastName;
    private String firstName;
    private String middleName;

    public Person(String lastName, String firstName, String middleName) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
    }
    public String getShortName() {
        StringBuilder sb = new StringBuilder();
        sb.append(lastName);
        sb.append(' ');
        if (firstName != null && firstName.length() > 0) {
            sb.append(firstName.charAt(0));
            sb.append('.');
        }
        if (middleName != null && middleName.length() > 0) {
            sb.append(middleName.charAt(0));
            sb.append('.');
        }
        return sb.toString();}
    @Override
    public String toString() {
        return getShortName();
    }
    public static void main(String[] args) {
        Person p1 = new Person("Иванов", "Иван", "Иванович");
        Person p2 = new Person("Петров", "Петр", null);
        Person p3 = new Person("Сидоров", null, "Сергеевич");
        Person p4 = new Person("Кузнецов", null, null);
        Person p5 = new Person("Смирнов", "", "Алексеевич");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
        System.out.println(p5);
    }
}