package ua.opnu.swaggerdemo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import ua.opnu.swaggerdemo.dto.CourseRequestDTO;
import ua.opnu.swaggerdemo.dto.CourseResponseDTO;
import ua.opnu.swaggerdemo.exception.ApiErrorResponse;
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
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Курс успішно створено",
                    content = @Content(schema = @Schema(implementation = CourseResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Курс із такою назвою вже існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<CourseResponseDTO> createCourse(@Valid @RequestBody CourseRequestDTO dto) {
        CourseResponseDTO created = courseService.createCourse(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати курс за ID", description = "Повертає повную інформацію про курс на основі його унікального ідентифікатора.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Курс успішно знайдено",
                    content = @Content(schema = @Schema(implementation = CourseResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Курс із вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<CourseResponseDTO> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    @GetMapping
    @Operation(summary = "Отримати список усіх курсів", description = "Повертає масив усіх доступних курсів у системі.")
    @ApiResponse(responseCode = "200", description = "Список успішно отримано")
    public ResponseEntity<List<CourseResponseDTO>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити існуючий курс", description = "Дозволяє змінити назву, опис або кредити курсу за його ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Курс успішно оновлено",
                    content = @Content(schema = @Schema(implementation = CourseResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Курс за вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Нова назва курсу вже зайнята",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<CourseResponseDTO> updateCourse(@PathVariable Long id, @Valid @RequestBody CourseRequestDTO dto) {
        return ResponseEntity.ok(courseService.updateCourse(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити курс за ID", description = "Повністю видаляє курс із бази даних на основі первинного ключа.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Курс успішно видалено (тіло відповіді порожнє)"),
            @ApiResponse(responseCode = "404", description = "Курс за вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}