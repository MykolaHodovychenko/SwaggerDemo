package ua.opnu.swaggerdemo.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import ua.opnu.swaggerdemo.dto.StudentRequestDTO;
import ua.opnu.swaggerdemo.dto.StudentResponseDTO;
import ua.opnu.swaggerdemo.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Tag(name = "Управління студентами", description = "Операції для реєстрації студентів, оновлення їхніх даних, перегляду профілів та запису на навчальні курси")
public class StudentController {

    private final StudentService studentService;

    // 1. Реєстрація студента
    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO dto) {
        StudentResponseDTO created = studentService.createStudent(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // 2. Отримання студента за ID (разом із його курсами)
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // 3. Отримання всіх студентів
    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // 4. Оновлення даних студента
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDTO dto) {
        return ResponseEntity.ok(studentService.updateStudent(id, dto));
    }

    // 5. Видалення студента
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    // 6. Запис студента на курс (Операція над зв'язком Many-to-Many)
    @PostMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<StudentResponseDTO> enrollStudentToCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {
        StudentResponseDTO updatedStudent = studentService.enrollStudentToCourse(studentId, courseId);
        return ResponseEntity.ok(updatedStudent);
    }
}