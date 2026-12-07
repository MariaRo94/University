package org.example.university.rest;

import org.example.university.entity.Gender;
import org.example.university.entity.Teacher;

import java.time.LocalDate;

public record TeacherResponse(
        Long id,
        String firstName,
        String lastName,
        String middleName,
        LocalDate birthDate,
        Gender gender
) {

    public static TeacherResponse from(Teacher teacher) {
        return new TeacherResponse(
                teacher.getId(),
                teacher.getFirstName(),
                teacher.getLastName(),
                teacher.getMiddleName(),
                teacher.getBirthDate(),
                teacher.getGender()
        );
    }
}
