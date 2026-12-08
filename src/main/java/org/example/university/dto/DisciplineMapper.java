package org.example.university.dto;

import org.example.university.entity.Discipline;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface DisciplineMapper {

    DisciplineDto toDto(Discipline discipline);

    Discipline toEntity(DisciplineDto disciplineDto);
}
