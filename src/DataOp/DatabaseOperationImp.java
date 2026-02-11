//public class DatabaseOperationImpl {
//
//}
package DataOp;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import Data.DataStore;
import models.Student;

public class DatabaseOperationImp implements DatabaseOperation{

@Override
public Student addStudent(Student s) {

s.setStudentId(DataStore.nextId++);
DataStore.students.add(s);
return s;
}

@Override
public Optional<Student> findById(int id) {

return DataStore.students.stream().filter(s->s.getStudentId()==id).findFirst();
}

@Override
public Optional<Student> updateGrade(int id, int newGrade) {
Optional<Student> opt=findById(id);
opt.ifPresent(s->s.setGrade(newGrade));
return opt;
}

@Override
public boolean deleteStudent(int id) {

return DataStore.students.removeIf(s->s.getStudentId()==id);
}

@Override
public List<String> getStudentNamesByDepartment(String major) {

return DataStore.students.stream().filter(s->s.getMajor().equalsIgnoreCase(major))
.map(Student::getName).collect(Collectors.toList());
}

@Override
public boolean areAllStudentsPassing(int passingGrade) {

return DataStore.students.stream().allMatch(s->s.getGrade()>=passingGrade);
}

@Override
public Optional<Student> getAnyStudentInDepartment(String major) {

return DataStore.students.stream().filter(s->s.getMajor().equalsIgnoreCase(major)).findAny();
}

@Override
public List<Student> getAllStudents() {

return new ArrayList<Student>(DataStore.students);
}

}