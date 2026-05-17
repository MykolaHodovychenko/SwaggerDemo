package ua.opnu.swaggerdemo.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import ua.opnu.swaggerdemo.dto.CourseRequestDTO;
import ua.opnu.swaggerdemo.dto.CourseResponseDTO;
import ua.opnu.swaggerdemo.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Tag(name = "Управління курсами", description = "Операції для створення, редагування, перегляду та видалення навчальних курсів")
public class CourseController {

    private final CourseService courseService;

    // 1. Створення курсу
    @PostMapping
    public ResponseEntity<CourseResponseDTO> createCourse(@Valid @RequestBody CourseRequestDTO dto) {
        CourseResponseDTO created = courseService.createCourse(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED); // Повертаємо статус 201 Created
    }

    // 2. Отримання курсу за ID
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id)); // Статус 200 OK
    }

    // 3. Отримання списку всіх курсів
    @GetMapping
    public ResponseEntity<List<CourseResponseDTO>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    // 4. Оновлення курсу
    @PutMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody CourseRequestDTO dto) {
        return ResponseEntity.ok(courseService.updateCourse(id, dto));
    }

    // 5. Видалення курсу
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build(); // Повертаємо статус 204 No Content
    }
}
