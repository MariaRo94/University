package org.example.university.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import org.example.university.entity.Gender;

import java.time.LocalDate;

public record TeacherDto(
        Long id,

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

}
