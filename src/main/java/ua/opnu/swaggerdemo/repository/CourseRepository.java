package ua.opnu.swaggerdemo.repository;

import ua.opnu.swaggerdemo.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // Перевірка, чи існує вже курс із такою назвою
    boolean existsByTitle(String title);
}