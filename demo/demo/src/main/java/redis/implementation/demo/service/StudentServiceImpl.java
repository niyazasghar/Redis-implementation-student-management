package redis.implementation.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import redis.implementation.demo.entity.Result;
import redis.implementation.demo.entity.Student;
import redis.implementation.demo.exception.StudentNotFoundException;
import redis.implementation.demo.repository.StudentRepository;

import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Later you can add @Cacheable("students") here if you want Redis
    @Override
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Later: @Cacheable(value = "student", key = "#id")
    @Autowired
    RedisService redisService;
    @Override
    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
    }

    // Later: @CacheEvict(value = {"students", "student"}, allEntries = true / key stuff)
    @Override
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long id, Student updated) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setDepartment(updated.getDepartment());

        return studentRepository.save(existing);
    }

    @Override
    public void deleteStudent(Long id) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
        studentRepository.delete(existing);
    }

    @Override
    public Result getResult(Long id) {

        String key = "result_" + id;

        // 1. Check Redis
        Result cached = redisService.get(key, Result.class);
        if (cached != null) {
            System.out.println("returning cached");
            return cached;   // return cached result
        }

        // 2. Fetch from DB
        Result result = studentRepository.getResultById(id);

        if (result != null) {
            // 3. Save to Redis with TTL (e.g., 5 minutes)
            redisService.set(key, result, 300);
        }

        return result;
    }

}
