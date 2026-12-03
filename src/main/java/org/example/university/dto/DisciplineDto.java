package org.example.university.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.example.university.entity.Discipline;

public record DisciplineDto(
        Long id,

        @NotBlank
        @Size(max = 16)
        String name,

        @Size(max = 100)
        String description
) {

    public static DisciplineDto from(Discipline discipline) {
        return new DisciplineDto(
                discipline.getId(),
                discipline.getName(),
                discipline.getDescription()
        );
    }

    public Discipline toEntity(Long id) {
        var discipline = new Discipline();
        discipline.setId(id);
        discipline.setName(name);
        discipline.setDescription(description);
        return discipline;
    }
}
