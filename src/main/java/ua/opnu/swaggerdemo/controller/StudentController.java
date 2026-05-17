package ua.opnu.swaggerdemo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import ua.opnu.swaggerdemo.dto.StudentRequestDTO;
import ua.opnu.swaggerdemo.dto.StudentResponseDTO;
import ua.opnu.swaggerdemo.exception.ApiErrorResponse;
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
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Студента успішно зареєстровано",
                    content = @Content(schema = @Schema(implementation = StudentResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Студент із таким email вже існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO dto) {
        StudentResponseDTO created = studentService.createStudent(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати профіль студента за ID", description = "Повертає детальну інформацію про студента разом із списком усіх курсів, на які він записаний.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Профіль студента успішно знайдено",
                    content = @Content(schema = @Schema(implementation = StudentResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Студента з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @GetMapping
    @Operation(summary = "Отримати список усіх студентів", description = "Повертає масив усіх зареєстрованих студентів.")
    @ApiResponse(responseCode = "200", description = "Список студентів успішно отримано")
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані студента", description = "Дозволяє змінити ім'я, прізвище або email студента.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані студента успішно оновлено",
                    content = @Content(schema = @Schema(implementation = StudentResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Студента за вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Новий email вже зайнятий іншим користувачем",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<StudentResponseDTO> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequestDTO dto) {
        return ResponseEntity.ok(studentService.updateStudent(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити студента за ID", description = "Повністю видаляє картку студента та скасовує всі його записи на курси.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Студента успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Студента за вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    @Operation(summary = "Записати студента на курс", description = "Створює зв'язок між студентом та навчальним курсом (операція Many-to-Many).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Студента успішно зараховано на курс",
                    content = @Content(schema = @Schema(implementation = StudentResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Студент вже вивчає цей курс",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Не знайдено студента або курс",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<StudentResponseDTO> enrollStudentToCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        StudentResponseDTO updatedStudent = studentService.enrollStudentToCourse(studentId, courseId);
        return ResponseEntity.ok(updatedStudent);
    }
}