package ua.opnu.swaggerdemo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // Головний бік зв'язку "Багато-до-багатьох" (тут створюється проміжна таблиця)
    @ManyToMany
    @JoinTable(
            name = "student_courses", // Назва проміжної таблиці в БД
            joinColumns = @JoinColumn(name = "student_id"), // Ключ цієї сутності
            inverseJoinColumns = @JoinColumn(name = "course_id") // Ключ пов'язаної сутності
    )
    @Builder.Default
    private Set<Course> courses = new HashSet<>();
}