package service;

import java.util.*;

import java.util.stream.Collectors;

import java.util.stream.Stream;

import DataOp.DatabaseOperationImp;

import DataOp.DatabaseOperation;

import models.Student;

public class StudentServicesImpl implements StudentServices {

    private DatabaseOperation db = new DatabaseOperationImp();
    public Student AddStudent(String name, int grade, String major) {

Student stu = new Student();

stu.setName(name);

stu.setGrade(grade);

stu.setMajor(major);

return db.addStudent(stu);

}

public List<Student> getAllStudents() {

return db.getAllStudents();
}

public Optional<Student> findStudentBtId(int id) {

return db.findById(id);

}

public Optional<Student> updateStudentGrade(int id, int newGrade) {

return db.updateGrade(id, newGrade);

}

public boolean deleteStudent(int id) {

return db.deleteStudent(id);

}

public List<String> getStudentNamesByMajor(String major) {

return db.getStudentNamesByDepartment(major);

}

public boolean areAllStudentPassing(int passingGrade) {

return db.areAllStudentsPassing(passingGrade);

}

public Optional<Student> getAnyStudentInMajor(String major) {

return db.getAnyStudentInDepartment(major);

}

}
