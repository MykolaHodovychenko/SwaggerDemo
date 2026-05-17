package ua.opnu.swaggerdemo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "Об'єкт відповіді з повною інформацією про курс")
public class CourseResponseDTO {

    @Schema(description = "Унікальний ідентифікатор курсу в базі даних (згенерований сервером)", example = "1")
    private Long id;

    @Schema(description = "Назва навчального курсу", example = "Advanced Use of Python for AI Tasks")
    private String title;

    @Schema(description = "Стислий опис програми курсу", example = "Базовий курс для ознайомлення з синтаксисом Python...")
    private String description;

    @Schema(description = "Кількість кредитів ECTS", example = "5")
    private Integer credits;
}