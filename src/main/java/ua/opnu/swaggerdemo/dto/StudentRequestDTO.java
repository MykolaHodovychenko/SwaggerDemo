package ua.opnu.swaggerdemo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Модель для реєстрації або зміни персональних даних студента")
public class StudentRequestDTO {

    @Schema(description = "Ім'я студента", example = "Іван", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Ім'я не може бути порожнім")
    @Size(min = 2, max = 50)
    private String firstName;

    @Schema(description = "Прізвище студента", example = "Петренко", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Прізвище не може бути порожнім")
    @Size(min = 2, max = 50)
    private String lastName;

    @Schema(description = "Електронна пошта (використовується як унікальний логін)", example = "petrenko@op.edu.ua", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Email є обов'язковим")
    @Email(message = "Некоректний формат email")
    private String email;
}