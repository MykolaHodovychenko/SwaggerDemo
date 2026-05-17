package ua.opnu.swaggerdemo.repository;

import ua.opnu.swaggerdemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Перевірка, чи існує вже студент із таким email
    boolean existsByEmail(String email);
}