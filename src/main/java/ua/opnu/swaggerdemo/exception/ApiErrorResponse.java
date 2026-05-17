package ua.opnu.swaggerdemo.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
public class ApiErrorResponse {

    private LocalDateTime timestamp;
    private Integer status;
    private String error;
    private String message;
    private String path;

    // Окреме поле для помилок валідації.
    // Анотація гарантує, що це поле з'явиться в JSON ТІЛЬКИ якщо воно не порожнє (не null).
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Map<String, String> validationErrors;
}
