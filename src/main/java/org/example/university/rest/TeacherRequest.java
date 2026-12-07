package org.example.university.rest;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import org.example.university.entity.Gender;
import org.example.university.entity.Teacher;

import java.time.LocalDate;

public record TeacherRequest(

        @NotBlank
        @Size(max = 16)
        String firstName,

        @NotBlank
        @Size(max = 16)
        String lastName,

        @Size(max = 255)
        String middleName,

        @NotNull
        @Past
        LocalDate birthDate,

        @NotNull
        Gender gender
) {

    public Teacher toEntity() {
        return toEntity(null);
    }

    public Teacher toEntity(Long id) {
        var teacher = new Teacher();
        teacher.setId(id);
        teacher.setFirstName(firstName);
        teacher.setLastName(lastName);
        teacher.setMiddleName(middleName);
        teacher.setBirthDate(birthDate);
        teacher.setGender(gender);
        return teacher;
    }
}
