package ua.opnu.swaggerdemo.mapper;

import ua.opnu.swaggerdemo.dto.CourseRequestDTO;
import ua.opnu.swaggerdemo.dto.CourseResponseDTO;
import ua.opnu.swaggerdemo.entity.Course;

public class CourseMapper {

    // Перетворення з вхідного DTO в Entity (для збереження в БД)
    public static Course toEntity(CourseRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return Course.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .credits(dto.getCredits())
                .build();
    }

    // Перетворення з Entity в вихідний DTO (для відправки клієнту)
    public static CourseResponseDTO toResponseDTO(Course course) {
        if (course == null) {
            return null;
        }
        return CourseResponseDTO.builder()
                .id(course.getId())
                .title(course.getTitle())
                .description(course.getDescription())
                .credits(course.getCredits())
                .build();
    }
}