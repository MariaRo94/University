package org.example.university.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "student")
@Getter
@Setter
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false, length = 16)
    private String name;

    @Column(name = "last_name", nullable = false, length = 16)
    private String lastName;

    @Column(name = "middle_name", length = 16)
    private String middleName;

    @Column(name = "date_birth", nullable = false)
    private LocalDate dateBirth;

    @Column(name = "gender", nullable = false, length = 6)
    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(name = "group_name", nullable = false, length = 16)
    private String groupName;

    @Column(name = "course_number", nullable = false, length = 32)
    private Integer courseNumber;

    @Column(name = "phone_number", nullable = false, length = 16)
    private String phoneNumber;

    @Column(name = "email", length = 16)
    private String email;

    @Column(name = "enrollment_date", nullable = false)
    private LocalDate enrollmentDate;

    @Column(name = "is_active")
    private boolean isActive;

    @OneToMany(mappedBy = "student")
    private Set<StudentTeacher> studentTeachers = new HashSet<>();
}
