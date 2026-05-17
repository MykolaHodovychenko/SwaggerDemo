package ua.opnu.swaggerdemo.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class StudentResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    // Вкладений список курсів, на які записаний студент
    private List<CourseResponseDTO> courses;
}