package DataOp;

import java.util.List;
import java.util.Optional;

import models.Student;

public interface DatabaseOperation {

Student addStudent(Student s);

List<Student> getAllStudents();

Optional<Student> findById(int id);

Optional<Student> updateGrade(int id, int newGrade);

boolean deleteStudent(int id);

List<String> getStudentNamesByDepartment(String major);

boolean areAllStudentsPassing(int passingGrade);

Optional<Student> getAnyStudentInDepartment(String major);

}