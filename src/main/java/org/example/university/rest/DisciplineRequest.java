package org.example.university.rest;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.example.university.entity.Discipline;

public record DisciplineRequest(

        @NotBlank
        @Size(max = 16)
        String name,

        @Size(max = 100)
        String description
) {

    public Discipline toEntity() {
        return toEntity(null);
    }

    public Discipline toEntity(Long id) {
        var discipline = new Discipline();
        discipline.setId(id);
        discipline.setName(name);
        discipline.setDescription(description);
        return discipline;
    }
}
