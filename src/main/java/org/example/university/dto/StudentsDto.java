package org.example.university.dto;

import jakarta.validation.constraints.*;
import org.example.university.entity.Gender;

import java.time.LocalDate;

public record StudentsDto(
        Long id,

        @NotBlank
        @Size(max = 16)
        String name,

        @NotBlank
        @Size(max = 16)
        String lastName,

        @Size(max = 16)
        String middleName,

        @NotNull
        @Past
        LocalDate dateBirth,

        @NotNull
        Gender gender,

        @NotBlank
        @Size(max = 16)
        String groupName,

        @NotNull
        @Positive
        Integer courseNumber,

        @NotBlank
        @Size(max = 16)
        String phoneNumber,

        @Email
        @Size(max = 16)
        String email,

        @NotNull
        @PastOrPresent
        LocalDate enrollmentDate,

        boolean isActive
) {
}
