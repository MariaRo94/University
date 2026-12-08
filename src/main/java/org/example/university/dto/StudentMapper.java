package org.example.university.dto;

import org.example.university.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StudentMapper {

    StudentsDto toDto(Student student);

    Student toEntity(StudentsDto studentsDto);
}
