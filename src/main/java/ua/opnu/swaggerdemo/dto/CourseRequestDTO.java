package ua.opnu.swaggerdemo.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data // Для DTO @Data використовувати безпечно (на відміну від Entity)
public class CourseRequestDTO {

    @NotBlank(message = "Назва курсу не може бути порожньою")
    @Size(min = 3, max = 100, message = "Назва курсу має містити від 3 до 100 символів")
    private String title;

    @Size(max = 500, message = "Опис не повинен перевищувати 500 символів")
    private String description;

    @NotNull(message = "Кількість кредитів є обов'язковою")
    @Min(value = 1, message = "Курс повинен мати хоча б 1 кредит")
    @Max(value = 30, message = "Кількість кредитів не може перевищувати 30")
    private Integer credits;
}