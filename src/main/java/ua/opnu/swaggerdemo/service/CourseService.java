package ua.opnu.swaggerdemo.service;

import ua.opnu.swaggerdemo.dto.CourseRequestDTO;
import ua.opnu.swaggerdemo.dto.CourseResponseDTO;
import ua.opnu.swaggerdemo.entity.Course;
import ua.opnu.swaggerdemo.exception.DuplicateResourceException;
import ua.opnu.swaggerdemo.exception.ResourceNotFoundException;
import ua.opnu.swaggerdemo.mapper.CourseMapper;
import ua.opnu.swaggerdemo.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    @Transactional
    public CourseResponseDTO createCourse(CourseRequestDTO dto) {
        if (courseRepository.existsByTitle(dto.getTitle())) {
            throw new DuplicateResourceException("Курс із назвою '" + dto.getTitle() + "' вже існує");
        }
        Course course = CourseMapper.toEntity(dto);
        Course savedCourse = courseRepository.save(course);
        return CourseMapper.toResponseDTO(savedCourse);
    }

    @Transactional(readOnly = true)
    public CourseResponseDTO getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Курс із ID " + id + " не знайдено"));
        return CourseMapper.toResponseDTO(course);
    }

    @Transactional(readOnly = true)
    public List<CourseResponseDTO> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(CourseMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public CourseResponseDTO updateCourse(Long id, CourseRequestDTO dto) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Курс із ID " + id + " не знайдено"));

        // Якщо назва змінюється, перевіряємо її на унікальність
        if (!existingCourse.getTitle().equals(dto.getTitle()) && courseRepository.existsByTitle(dto.getTitle())) {
            throw new DuplicateResourceException("Курс із назвою '" + dto.getTitle() + "' вже існує");
        }

        existingCourse.setTitle(dto.getTitle());
        existingCourse.setDescription(dto.getDescription());
        existingCourse.setCredits(dto.getCredits());

        return CourseMapper.toResponseDTO(courseRepository.save(existingCourse));
    }

    @Transactional
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Курс із ID " + id + " не знайдено");
        }
        courseRepository.deleteById(id);
    }
}