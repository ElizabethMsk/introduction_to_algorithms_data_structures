package pract11;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Student {
    private String firstName;
    private String lastName;
    private String specialty;
    private int year;
    private String group;
    private Date birthDate;

    public Student(String firstName, String lastName, String specialty, int year, String group, Date birthDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialty = specialty;
        this.year = year;
        this.group = group;
        this.birthDate = birthDate;
    }
    public String getBirthDateFormatted(String format) {
        if (birthDate == null) {
            return "Дата не указана";
        }
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        return sdf.format(birthDate);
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

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    @Override
    public String toString() {
        return lastName + " " + firstName +
                " Специальность: " + specialty +
                " Курс: " + year +
                " Группа: " + group +
                " Дата рождения: " + getBirthDateFormatted("dd.MM.yyyy")+
                " Дата рождения: " + getBirthDateFormatted("dd.MMMM.yyyy");
    }
}