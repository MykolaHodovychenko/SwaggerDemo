package ua.opnu.swaggerdemo.service;

import ua.opnu.swaggerdemo.dto.StudentRequestDTO;
import ua.opnu.swaggerdemo.dto.StudentResponseDTO;
import ua.opnu.swaggerdemo.entity.Course;
import ua.opnu.swaggerdemo.entity.Student;
import ua.opnu.swaggerdemo.exception.DuplicateResourceException;
import ua.opnu.swaggerdemo.exception.ResourceNotFoundException;
import ua.opnu.swaggerdemo.exception.StudentAlreadyEnrolledException;
import ua.opnu.swaggerdemo.mapper.StudentMapper;
import ua.opnu.swaggerdemo.repository.CourseRepository;
import ua.opnu.swaggerdemo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Transactional
    public StudentResponseDTO createStudent(StudentRequestDTO dto) {
        if (studentRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Студент із поштою " + dto.getEmail() + " вже зареєстрований");
        }
        Student student = StudentMapper.toEntity(dto);
        return StudentMapper.toResponseDTO(studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    public StudentResponseDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Студента з ID " + id + " не знайдено"));
        return StudentMapper.toResponseDTO(student);
    }

    @Transactional(readOnly = true)
    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(StudentMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO dto) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Студента з ID " + id + " не знайдено"));

        if (!existingStudent.getEmail().equals(dto.getEmail()) && studentRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Студент із поштою " + dto.getEmail() + " вже зареєстрований");
        }

        existingStudent.setFirstName(dto.getFirstName());
        existingStudent.setLastName(dto.getLastName());
        existingStudent.setEmail(dto.getEmail());

        return StudentMapper.toResponseDTO(studentRepository.save(existingStudent));
    }

    @Transactional
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Студента з ID " + id + " не знайдено");
        }
        studentRepository.deleteById(id);
    }

    // Метод запису студента на курс (Many-to-Many)
    @Transactional
    public StudentResponseDTO enrollStudentToCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Студента з ID " + studentId + " не знайдено"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Курс із ID " + courseId + " не знайдено"));

        // Перевіряємо, чи студент вже не записаний на цей курс
        if (student.getCourses().contains(course)) {
            throw new StudentAlreadyEnrolledException(
                    "Студент " + student.getLastName() + " вже записаний на курс '" + course.getTitle() + "'");
        }

        // Додаємо курс до колекції студента
        student.getCourses().add(course);

        // Зберігаємо власника зв'язку
        Student updatedStudent = studentRepository.save(student);
        return StudentMapper.toResponseDTO(updatedStudent);
    }
}