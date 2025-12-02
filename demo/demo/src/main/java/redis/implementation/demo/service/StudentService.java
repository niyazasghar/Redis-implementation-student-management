package redis.implementation.demo.service;



import redis.implementation.demo.entity.Result;
import redis.implementation.demo.entity.Student;

import java.util.List;

public interface StudentService {

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student createStudent(Student student);

    Student updateStudent(Long id, Student student);

    void deleteStudent(Long id);

    Result getResult(Long id);
}
