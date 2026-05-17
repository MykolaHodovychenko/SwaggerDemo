package ua.opnu.swaggerdemo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Модель вхідних даних для створення або оновлення навчального курсу")
public class CourseRequestDTO {

    @Schema(
            description = "Унікальна назва навчального курсу",
            example = "Advanced Use of Python for AI Tasks",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Назва курсу не може бути порожньою")
    @Size(min = 3, max = 100)
    private String title;

    @Schema(
            description = "Стислий опис програми курсу, ключових тем та цільової авдиторії",
            example = "Базовий курс для ознайомлення з синтаксисом Python для новачків, включаючи роботу з масивами та структурами даних."
    )
    @Size(max = 500)
    private String description;

    @Schema(
            description = "Кількість кредитів ECTS за успішне проходження курсу",
            example = "5",
            minimum = "1",
            maximum = "30",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Кількість кредитів є обов'язковою")
    @Min(1) @Max(30)
    private Integer credits;
}