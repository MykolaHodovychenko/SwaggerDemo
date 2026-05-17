package ua.opnu.swaggerdemo.mapper;

import ua.opnu.swaggerdemo.dto.StudentRequestDTO;
import ua.opnu.swaggerdemo.dto.StudentResponseDTO;
import ua.opnu.swaggerdemo.entity.Student;

import java.util.Collections;
import java.util.stream.Collectors;

public class StudentMapper {

    // З Request DTO в Entity
    public static Student toEntity(StudentRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return Student.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .build();
    }

    // З Entity в Response DTO (із вкладеним маппінгом курсів)
    public static StudentResponseDTO toResponseDTO(Student student) {
        if (student == null) {
            return null;
        }
        return StudentResponseDTO.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .email(student.getEmail())
                // Мапимо колекцію курсів. Використовуємо CourseMapper, створений вище.
                .courses(student.getCourses() != null ?
                        student.getCourses().stream()
                                .map(CourseMapper::toResponseDTO)
                                .collect(Collectors.toList())
                        : Collections.emptyList())
                .build();
    }
}
