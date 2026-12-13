package ua.kpi;

import java.util.Objects;

public class Student {
    private String firstName;
    private String lastName;
    private int age;
    private int enrollmentYear;
    private int course;
    private String group;
    private String specialty;
    private double averageGrade;


    Student(String firstName, String lastName, int age, int enrollmentYear, int course, String group, String specialty,
            double averageGrade)
    {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.enrollmentYear = enrollmentYear;
        this.course = course;
        this.group = group;
        this.specialty = specialty;
        this.averageGrade = averageGrade;
    }

    @Override
    public boolean equals(Object otherObject){
        if (this == otherObject) return true;
        if (otherObject == null) return false;
        if (getClass() != otherObject.getClass()) return false;
        Student s = (Student)otherObject;
        return this.age == s.age && this.enrollmentYear == s.enrollmentYear && this.course == s.course &&
                Objects.equals(this.firstName, s.firstName) && Objects.equals(this.lastName, s.lastName) &&
                Objects.equals(this.group, s.group) && Objects.equals(this.specialty, s.specialty) &&
                Double.compare(this.averageGrade, s.averageGrade) == 0;
    }

    @Override
    public int hashCode(){

        return Objects.hash(firstName, lastName, age, enrollmentYear, course, group, specialty, averageGrade);
    }

    @Override
    public String toString(){
        return "First Name: " + firstName + "\n" +
                "Last Name: " + lastName + "\n" +
                "Age: " + age + "\n" +
                "Enrollment Year: " + enrollmentYear + "\n" +
                "Course: " + course + "\n" +
                "Group: " + group + "\n" +
                "Specialty: " + specialty + "\n" +
                "Average Grade: " + averageGrade;
    }
}
