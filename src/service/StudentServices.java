package service;

import java.util.List;

import java.util.Optional;

import models.Student;

public interface StudentServices {

public Student AddStudent(String name,int grade,String major);

public List<Student> getAllStudents();

public Optional<Student> findStudentBtId(int id);

public Optional<Student> updateStudentGrade(int id,int newGrade);

public boolean deleteStudent(int id);

public List<String> getStudentNamesByMajor(String major);

public boolean areAllStudentPassing(int passingGrade);

public Optional<Student> getAnyStudentInMajor(String major);

 

}