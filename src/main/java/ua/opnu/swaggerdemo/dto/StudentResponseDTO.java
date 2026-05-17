package ua.opnu.swaggerdemo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
@Schema(description = "Об'єкт відповіді з профілем студента та переліком його дисциплін")
public class StudentResponseDTO {

    @Schema(description = "Унікальний ідентифікатор студента", example = "102")
    private Long id;

    @Schema(description = "Ім'я студента", example = "Іван")
    private String firstName;

    @Schema(description = "Прізвище студента", example = "Петренко")
    private String lastName;

    @Schema(description = "Електронна пошта", example = "petrenko@op.edu.ua")
    private String email;

    @Schema(description = "Список усіх курсів, на які зараз зарахований цей студент")
    private List<CourseResponseDTO> courses;
}