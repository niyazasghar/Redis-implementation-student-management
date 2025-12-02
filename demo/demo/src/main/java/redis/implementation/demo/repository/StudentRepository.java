package redis.implementation.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import redis.implementation.demo.entity.Result;
import redis.implementation.demo.entity.Student;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    @Query("SELECT new redis.implementation.demo.entity.Result(s.marks, s.grade) " +
            "FROM Student s WHERE s.id = :id")
    Result getResultById(@Param("id") Long id);
}
