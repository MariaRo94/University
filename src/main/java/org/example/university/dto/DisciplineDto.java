package org.example.university.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DisciplineDto(
        Long id,

        @NotBlank
        @Size(max = 16)
        String name,

        @Size(max = 100)
        String description
) {

}
