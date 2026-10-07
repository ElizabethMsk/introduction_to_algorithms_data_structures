package pract10;
public class Student {
    private String firstName;
    private String lastName;
    private String specialty;
    private int year;
    private String group;
    public Student(String firstName, String lastName, String specialty, int year, String group) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialty = specialty;
        this.year = year;
        this.group = group;
    }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getName() { return firstName + " " + lastName; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public String getGroup() { return group; }
    public void setGroup(String group) { this.group = group; }
    @Override
    public String toString() {
        return lastName + " " + firstName + " Speciality: " + specialty + " Year: " + year + " Group: " + group;
    }
}