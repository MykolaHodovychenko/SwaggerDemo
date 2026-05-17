package ua.opnu.swaggerdemo.controller;

import io.swagger.v3.oas.annotations.Operation;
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

    @PostMapping
    @Operation(summary = "Реєстрація нового студента", description = "Створює новий запис студента в системі. Електронна пошта повинна бути унікальною.")
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO dto) {
        StudentResponseDTO created = studentService.createStudent(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати профіль студента за ID", description = "Повертає детальну інформацію про студента разом із списком усіх курсів, на які він записаний.")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @GetMapping
    @Operation(summary = "Отримати список усіх студентів", description = "Повертає масив усіх зареєстрованих студентів. Для кожного студента підтягується список його курсів.")
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані студента", description = "Дозволяє змінити ім'я, прізвище або email студента. Перевіряє унікальність email, якщо він змінюється.")
    public ResponseEntity<StudentResponseDTO> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequestDTO dto) {
        return ResponseEntity.ok(studentService.updateStudent(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити студента за ID", description = "Повністю видаляє картку студента та скасовує всі його записи на курси з проміжної таблиці.")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    @Operation(summary = "Записати студента на курс", description = "Створює зв'язок між студентом та навчальним курсом у проміжній таблиці (операція Many-to-Many).")
    public ResponseEntity<StudentResponseDTO> enrollStudentToCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        StudentResponseDTO updatedStudent = studentService.enrollStudentToCourse(studentId, courseId);
        return ResponseEntity.ok(updatedStudent);
    }
}