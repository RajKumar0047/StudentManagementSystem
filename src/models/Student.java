package models;

import java.time.LocalDate;
import java.util.List;

public class Student {

    private int studentId;
    private String name;
    private int grade;
    private String major;
    private int enrollmentYear;
    private boolean isFullTime;
    private List<String> course;
    private LocalDate dateOfBirth;

    public Student() {

    }

    public Student(int studentId, String name, int grade, String major, int enrollmentYear, boolean isFullTime,

            List<String> course, LocalDate dateOfBirth) {
        super();

        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
        this.major = major;
        this.enrollmentYear = enrollmentYear;
        this.isFullTime = isFullTime;
        this.course = course;
        this.dateOfBirth = dateOfBirth;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getEnrollmentYear() {
        return enrollmentYear;
    }

    public void setEnrollmentYear(int enrollmentYear) {
        this.enrollmentYear = enrollmentYear;
    }

    public boolean isFullTime() {
        return isFullTime;
    }

    public void setFullTime(boolean isFullTime) {
        this.isFullTime = isFullTime;
    }

    public List<String> getCourse() {
        return course;
    }

    public void setCourse(List<String> course) {

        this.course = course;

    }

    public LocalDate getDateOfBirth() {

        return dateOfBirth;

    }

    public void setDateOfBirth(LocalDate dateOfBirth) {

        this.dateOfBirth = dateOfBirth;

    }

    @Override

    public String toString() {

        return "Student :- [studentId=" + studentId + ", name=" + name + ", grade=" + grade + ", major=" + major + "]"

        ;

    }

}