package ua.opnu.swaggerdemo.controller;

import io.swagger.v3.oas.annotations.Operation;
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

    @PostMapping
    @Operation(summary = "Створити новий курс", description = "Додає новий унікальний курс до системи. Назва курсу не повинна дублюватися.")
    public ResponseEntity<CourseResponseDTO> createCourse(@Valid @RequestBody CourseRequestDTO dto) {
        CourseResponseDTO created = courseService.createCourse(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати курс за ID", description = "Повертає повну інформацію про курс на основі його унікального ідентифікатора.")
    public ResponseEntity<CourseResponseDTO> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    @GetMapping
    @Operation(summary = "Отримати список усіх курсів", description = "Повертає масив усіх доступних курсів у системі. Якщо курсів немає, повертає порожній масив.")
    public ResponseEntity<List<CourseResponseDTO>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити існуючий курс", description = "Дозволяє змінити назву, опис або кредити курсу за його ID. Перевіряє унікальність назви, якщо вона змінюється.")
    public ResponseEntity<CourseResponseDTO> updateCourse(@PathVariable Long id, @Valid @RequestBody CourseRequestDTO dto) {
        return ResponseEntity.ok(courseService.updateCourse(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити курс за ID", description = "Повністю видаляє курс із бази даних на основі первинного ключа.")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}