package org.example.university.rest;

import org.example.university.entity.Discipline;

public record DisciplineResponse(
        Long id,
        String name,
        String description
) {

    public static DisciplineResponse from(Discipline discipline) {
        return new DisciplineResponse(
                discipline.getId(),
                discipline.getName(),
                discipline.getDescription()
        );
    }
}
